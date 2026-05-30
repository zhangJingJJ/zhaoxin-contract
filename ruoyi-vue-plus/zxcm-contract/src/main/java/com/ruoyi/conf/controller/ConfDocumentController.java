/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.conf.controller;

import lombok.extern.slf4j.Slf4j;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.alibaba.druid.util.StringUtils;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.treeutil.SumTree;
import com.ruoyi.common.utils.treeutil.TreeDotUtils;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.conf.domain.ConfDocument;
import com.ruoyi.conf.domain.bo.Chunk;
import com.ruoyi.conf.domain.bo.ConfDocumentBo;
import com.ruoyi.conf.domain.vo.document.DocumentCrForm;
import com.ruoyi.conf.domain.vo.document.DocumentFolderTreeModel;
import com.ruoyi.conf.domain.vo.document.DocumentFolderTreeVO;
import com.ruoyi.conf.domain.vo.document.DocumentInfoVO;
import com.ruoyi.conf.domain.vo.document.DocumentListVO;
import com.ruoyi.conf.domain.vo.document.DocumentUpForm;
import com.ruoyi.conf.service.IDocumentService;
import com.ruoyi.conf.util.JsonUtil;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;

@Api(value = "存量合同文件管理功能", tags = {"存量合同文件管理功能"})
@RestController
@RequestMapping("/conf/document")
@Slf4j
public class ConfDocumentController {

    @Autowired
    private IDocumentService documentService;
    private static final int MAX_FILE_SIZE = 1024 * 1024 * 50; // 50MB
    List<String> allId = new ArrayList<String>();
    List<String> allFile = new ArrayList<String>();

    /**
     * 文件列表
     *
     * @param id 主键
     * @return
     */
    @Operation(summary = "文件列表查询")
    @GetMapping("/{id}")
    @Parameters({@Parameter(name = "id", description = "主键", required = true),})
    @SaCheckPermission("conf:document:manage")
    public R<DocumentInfoVO> info(@PathVariable("id") String id) {
        ConfDocument entity = documentService.getInfo(id);
        DocumentInfoVO vo = JsonUtil.getJsonToBean(entity, DocumentInfoVO.class);
        // 截取后缀
        String[] fullName = vo.getFullName().split("\\.");
        if (fullName.length > 1) {
            String fullNames = "";
            for (int i = 0; i < fullName.length - 1; i++) {
                if (i > 0) {
                    fullNames += "." + fullName[i];
                } else {
                    fullNames += fullName[i];
                }
            }
            vo.setFullName(fullNames);
        }
        return R.ok(vo);
    }

    /**
     * 新建
     *
     * @param documentCrForm 新建模型
     * @return
     */
    @Operation(summary = "新建文件")
    @PostMapping
    @Parameters({@Parameter(name = "documentCrForm", description = "文档模型", required = true),})
    @SaCheckPermission("conf:document:manage")
    public R<Object> create(@RequestBody @Valid DocumentCrForm documentCrForm) {
        ConfDocument entity = JsonUtil.getJsonToBean(documentCrForm, ConfDocument.class);
        if (documentService.isExistByFullName(documentCrForm.getFullName(), entity.getId(),
            documentCrForm.getParentId())) {
            return R.fail("文件夹名称不能重复");
        }
        entity.setEnabledMark("1");
        documentService.create(entity);
        return R.ok("新建成功");
    }

    /**
     * 修改
     *
     * @param id 主键
     * @param documentUpForm 修改模型
     * @return
     */
    @Operation(summary = "修改文件信息")
    @PutMapping("/{id}")
    @Parameters({@Parameter(name = "id", description = "主键", required = true),
        @Parameter(name = "documentUpForm", description = "文档模型", required = true),})
    @SaCheckPermission("conf:document:manage")
    public R update(@PathVariable("id") String id, @RequestBody @Valid DocumentUpForm documentUpForm) {
        ConfDocument entity = JsonUtil.getJsonToBean(documentUpForm, ConfDocument.class);
        if (documentService.isExistByFullName(documentUpForm.getFullName(), id, documentUpForm.getParentId())) {
            return R.fail("文件夹名称不能重复");
        }
        ConfDocument info = documentService.getInfo(id);
        // 获取后缀名
        String[] fullName = info.getFullName().split("\\.");
        if (fullName.length > 1) {
            entity.setFullName(entity.getFullName() + "." + fullName[fullName.length - 1]);
        }
        boolean flag = documentService.update(id, entity);
        if (flag == false) {
            return R.fail("更新失败，数据不存在");
        }
        return R.ok("更新成功");
    }

    /**
     * 删除
     *
     * @param id 主键
     * @return
     */
    @Operation(summary = "删除文件")
    @DeleteMapping("/{id}")
    @Parameters({@Parameter(name = "id", description = "主键", required = true),})
    @SaCheckPermission("conf:document:manage")
    public R delete(@PathVariable("id") String id) {
        ConfDocument entity = documentService.getInfo(id);
        if (entity != null) {
            List<ConfDocument> allList = documentService.getAllList(entity.getId());
            if (allList.size() > 0) {
                return R.fail("删除失败，该文件夹存在数据");
            }
            documentService.delete(entity);
            return R.ok("删除成功");
        }
        return R.fail("删除失败，数据不存在");
    }

    /**
     * 删除全部
     *
     * @return
     */
    @Operation(summary = "删除全部文件")
    @DeleteMapping("/delAll")
    @SaCheckPermission("conf:document:manage")
    public R deleteAll() {
        documentService.deleteAll();
        return R.ok("删除成功");
    }

    /**
     * 列表
     *
     * @param id 主键
     * @return
     * @return
     */
    @Operation(summary = "获取文档管理列表（文件夹树）")
    @GetMapping("/FolderTree/{id}")
    @Parameters({@Parameter(name = "id", description = "主键", required = true),})
    @SaCheckPermission("conf:document:manage")
    public R<List<DocumentFolderTreeVO>> folderTree(@PathVariable("id") String id) {
        List<ConfDocument> data = documentService.getFolderList();
        if (!"0".equals(id)) {
            data.remove(documentService.getInfo(id));
        }
        List<DocumentFolderTreeModel> treeList = new ArrayList<>();
        DocumentFolderTreeModel model = new DocumentFolderTreeModel();
        model.setId("-1");
        model.setFullName("全部文档");
        model.setParentId("0");
        model.setIcon("0");
        treeList.add(model);
        for (ConfDocument entity : data) {
            DocumentFolderTreeModel treeModel = new DocumentFolderTreeModel();
            treeModel.setId(entity.getId());
            treeModel.setFullName(entity.getFullName());
            treeModel.setParentId(entity.getParentId());
            treeModel.setIcon("fa fa-folder");
            treeList.add(treeModel);
        }
        List<SumTree<DocumentFolderTreeModel>> trees = TreeDotUtils.convertListToTreeDot(treeList);
        List<DocumentFolderTreeVO> listVO = JsonUtil.getJsonToList(trees, DocumentFolderTreeVO.class);
        return R.ok(listVO);
    }

    /**
     * 列表（全部文档）
     *
     * @param page 分页模型
     * @return
     * @return
     */
    @Operation(summary = "获取文档管理列表（全部文档）")
    @GetMapping
    @SaCheckPermission("conf:document:manage")
    public R<List<DocumentListVO>> allList(ConfDocumentBo document) {
        if (document.getParentId() == null) {
            document.setParentId("0");
        }
        List<ConfDocument> data = documentService.getAllList(document.getParentId());
        if (!StringUtils.isEmpty(document.getKeyword())) {
            data =
                data.stream().filter(t -> t.getFullName().contains(document.getKeyword())).collect(Collectors.toList());
        }
        List<DocumentListVO> list = JsonUtil.getJsonToList(data, DocumentListVO.class);

        return R.ok(list);
    }

    // /**
    // * 上传文件
    // *
    // * @param documentUploader 上传模型
    // * @return
    // * @throws IOException
    // */
    // @Operation(summary = "文档管理上传文件")
    // @PostMapping("/Uploader")
    // @SaCheckPermission("conf:document:manage")
    // public R uploader(DocumentUploader documentUploader) throws IOException {
    // String fileName = documentUploader.getFile().getOriginalFilename();
    // List<ConfDocument> data = documentService.getAllList(documentUploader.getParentId());
    // String finalFileName = fileName;
    // data = data.stream().filter(t -> finalFileName.equals(t.getFullName())).collect(Collectors.toList());
    // if (data.size() > 0) {
    // fileName = DateUtil.now() + "-" + fileName;
    // }
    // String fileType = FileUploadUtils.getFileType(documentUploader.getFile());
    // String filePath = RuoYiConfig.getContractStockPath();
    // String name = UUID.fastUUID().toString();
    // // 上传
    // String saveFileName = FileUploadUtils.upload(filePath, documentUploader.getFile());
    // ConfDocument entity = new ConfDocument();
    // entity.setType(1);
    // entity.setFullName(saveFileName);
    // entity.setParentId(documentUploader.getParentId());
    // entity.setFileExtension(fileType);
    // entity.setFilePath(name + "." + fileType);
    // entity.setFileSize(String.valueOf(documentUploader.getFile().getSize()));
    // documentService.create(entity);
    // return R.ok("上传成功");
    // }

    /**
     * 下载文件
     *
     * @param id 主键
     * @return
     * @throws IOException
     */
    @Operation(summary = "获取下载文件链接")
    @PostMapping("/Download/{id}")
    @Parameters({@Parameter(name = "id", description = "主键", required = true),})
    @SaCheckPermission("conf:document:manage")
    public void download(@PathVariable("id") String id, HttpServletResponse response) throws IOException {
        ConfDocument confFile = documentService.getInfo(id);
        if (ObjectUtil.isNull(confFile)) {
            throw new ServiceException("文件数据不存在!");
        }
        // 本地资源路径
        String localPath = RuoYiConfig.getContractStockPath();
        String downloadPath = localPath + File.separator + confFile.getFilePath();
        // 下载名称
        String downloadName = confFile.getFullName();
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
        FileUtils.setAttachmentResponseHeader(response, downloadName);
        FileUtils.writeBytes(downloadPath, response.getOutputStream());
    }

    /**
     * 文件/夹移动到
     *
     * @param id 主键值
     * @param toId 将要移动到Id
     * @return
     */
    @Operation(summary = "移动文件/文件夹")
    @PutMapping("/{id}/Actions/MoveTo/{toId}")
    @Parameters({@Parameter(name = "id", description = "主键", required = true),
        @Parameter(name = "toId", description = "将要移动到Id", required = true),})
    @SaCheckPermission("conf:document:manage")
    public R moveTo(@PathVariable("id") String id, @PathVariable("toId") String toId) {
        if (id.equals(toId)) {
            return R.fail("不能移动到自己的文件夹");
        }
        boolean flag = documentService.moveTo(id, toId);
        if (flag == false) {
            return R.fail("更新失败，数据不存在");
        }
        return R.ok("更新成功");
    }

    @Operation(summary = "分片上传获取")
    @GetMapping("/merge")
    public R<Object> checkChunk(Chunk chunk) {
        String type = chunk.getExtension();
        String identifier = chunk.getUniqueIdentifier();
        allId.add(identifier);
        // 如果是第一个上传，要清空以前的所有分片数据
        File tempDir = new File(RuoYiConfig.getContractStockPath());
        if (chunk.getChunkNumber() == 1) {
            // 删除所有的分片文件
            File[] files = tempDir.listFiles((dir, name) -> name.startsWith(chunk.getUniqueIdentifier()));
            for (File f : files) {
                try {
                FileUtil.del(f);
                }catch(Exception e) {
                    log.error("删除临时文件失败", e);
                }
            }
        }

        return R.ok();
    }

    /**
     * 分片组装
     *
     * @param mergeChunkDto 合并模型
     * @return
     */
    @Operation(summary = "分片组装")
    @PostMapping("/merge")
    @SaCheckPermission("conf:document:manage")
    public R<Object> merge(Chunk mergeChunkDto, @RequestParam("file") MultipartFile file,
        @RequestParam("chunkNumber") int chunkNumber, @RequestParam("totalChunks") int totalChunks) {
        // 生成文件的唯一标识
        File tempDir = new File(RuoYiConfig.getContractStockPath());
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }

        // 保存分片
        Path tempFile = Paths.get(RuoYiConfig.getContractStockPath(),
            mergeChunkDto.getUniqueIdentifier() + "-chunk-" + mergeChunkDto.getChunkNumber());
        try {
            allFile.add(tempFile.toString());
            file.transferTo(tempFile);
        } catch (IOException e) {
            log.error("上传文件失败", e);
            return R.fail("上传失败");
        }

        // 验证是否所有分片都已上传
        File[] files = tempDir.listFiles((dir, name) -> name.startsWith(mergeChunkDto.getUniqueIdentifier()));
        if (files.length == totalChunks) {
            try {
                // 重组分片
                String fileName = UUID.fastUUID().toString();
                Path finalFile = Paths.get(RuoYiConfig.getContractStockPath(),
                    fileName + "." + FileUtil.extName(mergeChunkDto.getRelativePath()));
                Files.createDirectories(finalFile.getParent());
                FileUploadUtils.mergeFiles(files, finalFile);
                uploaderVO(finalFile.toFile(), mergeChunkDto);
                // 记录到数据库
                return R.ok("文件上传成功");
            } catch (IOException e) {
                R.fail("文件合成失败");
            }
        } else {
            R.ok();
        }
        return R.ok();
    }

    public static List<File> getFile(File file) {
        List<File> list = new ArrayList<>();
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return list;
        } else {
            for (File f : fileArray) {
                if (f.isFile()) {
                    list.add(0, f);
                }
            }
        }
        return list;
    }

    /**
     * 封装上传附件
     *
     * @param file
     * @param parentId
     * @return
     * @throws IOException
     */
    private void uploaderVO(File file, Chunk mergeChunkDto) throws IOException {
        String fileType = FileUtil.extName(file);
        String fileName = mergeChunkDto.getRelativePath();
        List<ConfDocument> data = documentService.getAllList(mergeChunkDto.getParentId());
        String realFileName = fileName;
        data = data.stream().filter(t -> realFileName.equals(t.getFullName())).collect(Collectors.toList());
        if (data.size() > 0) {
            fileName = DateUtil.now() + "-" + fileName;
        }
        // 上传
        ConfDocument entity = new ConfDocument();
        entity.setType(1);
        entity.setFullName(fileName);
        entity.setParentId(mergeChunkDto.getParentId());
        entity.setFileExtension(fileType);
        entity.setFilePath(file.getName());
        entity.setFileSize(String.valueOf(mergeChunkDto.getTotalSize()));
        documentService.create(entity);
    }

}
