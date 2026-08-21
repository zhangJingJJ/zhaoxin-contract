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

package com.ruoyi.system.service.impl;

import lombok.extern.slf4j.Slf4j;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.executor.keygen.Jdbc3KeyGenerator;
import org.apache.ibatis.executor.keygen.KeyGenerator;
import org.apache.ibatis.executor.keygen.NoKeyGenerator;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.enums.SqlMethod;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.baomidou.mybatisplus.core.toolkit.StringPool;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.sql.SqlScriptUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.system.domain.SysRoleMenu;
import com.ruoyi.system.domain.SysTenant;
import com.ruoyi.system.domain.SysTenantModule;
import com.ruoyi.system.domain.SysUserDept;
import com.ruoyi.system.domain.bo.SysTenantBo;
import com.ruoyi.system.domain.vo.SysBusinessModuleVo;
import com.ruoyi.system.domain.vo.SysTenantVo;
import com.ruoyi.system.mapper.SysBusinessModuleMapper;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.mapper.SysRoleMenuMapper;
import com.ruoyi.system.mapper.SysTenantMapper;
import com.ruoyi.system.mapper.SysTenantModuleMapper;
import com.ruoyi.system.mapper.SysUserDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysTenantService;

import cn.dev33.satoken.secure.BCrypt;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import lombok.RequiredArgsConstructor;

/**
 * 租户管理Service业务层处理
 *
 * @author ruoyi
 * @date 2022-03-20
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class SysTenantServiceImpl implements ISysTenantService {

	private final SysTenantMapper baseMapper;

	private final SysDeptMapper deptMapper;

	private final SysUserMapper userMapper;
	
	private final SysUserDeptMapper userDeptMapper;

	private final SysBusinessModuleMapper sysBusinessModuleMapper;

	private final SysTenantModuleMapper sysTenantModuleMapper;

	private final JdbcTemplate jdbcTemplate;
	private final SysRoleMapper sysRoleMapper;
	private final SysRoleMenuMapper sysRoleMenuMapper;

	/**
	 * 查询租户管理
	 *
	 * @param id 租户管理主键
	 * @return 租户管理
	 */
	@Override
	public SysTenantVo queryById(Long id) {
		return baseMapper.selectVoById(id);
	}

	/**
	 * 根据租户id 查询购买模块
	 *
	 * @param tenantId
	 * @return
	 */
	@Override
	public List<SysBusinessModuleVo> queryBusinessModuleByTenantId(String tenantId) {
		// TODO 根据id查询租户购买模块
		return sysBusinessModuleMapper.selectBusinessModuleByTenantId(tenantId);
	}

	/**
	 * 新增租户购买管理
	 *
	 * @param tms 租户管理
	 * @return 结果
	 */
	@Override
	public Boolean insertOrUpdateBuyModule(List<SysTenantModule> tms) {
		int index = 0;
		for (SysTenantModule vo : tms) {
			if (vo.getId() != null) {
				index = sysTenantModuleMapper.updateById(vo);
			} else {
				index = sysTenantModuleMapper.insert(vo);
			}
		}
		return index > 0;
	}

	/**
	 * 查询租户管理列表
	 *
	 * @param bo 租户管理
	 * @return 租户管理
	 */
	@Override
	public TableDataInfo<SysTenantVo> queryPageList(SysTenantBo bo, PageQuery pageQuery) {
		LambdaQueryWrapper<SysTenant> lqw = buildQueryWrapper(bo);
		Page<SysTenantVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
		return TableDataInfo.build(result);
	}

	/**
	 * 查询租户管理列表
	 *
	 * @param bo 租户管理
	 * @return 租户管理
	 */
	@Override
	public List<SysTenantVo> queryList(SysTenantBo bo) {
		LambdaQueryWrapper<SysTenant> lqw = buildQueryWrapper(bo);
		return baseMapper.selectVoList(lqw);
	}

	private LambdaQueryWrapper<SysTenant> buildQueryWrapper(SysTenantBo bo) {
		Map<String, Object> params = bo.getParams();
		LambdaQueryWrapper<SysTenant> lqw = Wrappers.lambdaQuery();
		lqw.ne(true, SysTenant::getTenantId, "000000");
		lqw.like(StringUtils.isNotBlank(bo.getContact()), SysTenant::getContact, bo.getContact());
		lqw.like(StringUtils.isNotBlank(bo.getManagerName()), SysTenant::getManagerName, bo.getManagerName());
		lqw.like(StringUtils.isNotBlank(bo.getName()), SysTenant::getName, bo.getName());
		lqw.like(StringUtils.isNotBlank(bo.getTenantId()), SysTenant::getTenantId, bo.getTenantId());
		return lqw;
	}

	/**
	 * 新增租户管理
	 *
	 * @param bo 租户管理
	 * @return 结果
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
	public Boolean insertByBo(SysTenantBo bo) {
		SysTenant add = BeanUtil.toBean(bo, SysTenant.class);
		validEntityBeforeSave(add);
		boolean flag = baseMapper.insert(add) > 0;
		try {
			this.initTenant(add.getTenantId());
		} catch (Exception e) {
			log.error("初始化租户数据失败", e);
			throw new ServiceException("初始化租户数据失败");
		}
		return flag;
	}

	/**
	 * 修改租户管理
	 *
	 * @param bo 租户管理
	 * @return 结果
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
	public Boolean updateByBo(SysTenantBo bo) {
		SysTenant update = BeanUtil.toBean(bo, SysTenant.class);
		if (update.getId() == null) {
			throw new ServiceException("更新时缺少主键！");
		}
		validEntityBeforeSave(update);
		return baseMapper.updateById(update) > 0;
	}

	/**
	 * 保存前的数据校验
	 *
	 * @param entity 实体类数据
	 */
	private void validEntityBeforeSave(SysTenant entity) {
		if (entity.getId() != null) {
			SysTenantVo sysTenantVo = baseMapper.selectVoById(entity.getId());
			// 判断修改的手机号是否在租户下重复
			Map<String, Object> map = new HashMap(2);
			map.put("userName", entity.getManagerName());
			map.put("tenantId", entity.getTenantId());
			SysUser sysUserByUserName = userMapper.selectUserByUserNameAndTenantId(map);
			if (sysUserByUserName != null) {
				if (sysUserByUserName.getUserId().longValue() != sysTenantVo.getUserId().longValue()) {
					// 更换租户管理员
					SysUser sysUser = new SysUser();
					sysUser.setUserId(sysTenantVo.getUserId());
					sysUser.setTenantAdmin("0");
					userMapper.updateTenantAdminByUserId(sysUser);
					sysUser = new SysUser();
					sysUser.setUserId(sysUserByUserName.getUserId());
					sysUser.setPhonenumber("");
					sysUser.setUserName(entity.getManagerName());
					sysUser.setNickName(entity.getName() + "管理员");
					sysUser.setUserType("sys_user");
					sysUser.setTenantAdmin("1");
					userMapper.updateTenantAdminByUserId(sysUser);
					entity.setUserId(sysUserByUserName.getUserId());
					return;
				}
			}
			SysUser sysUser = new SysUser();
			sysUser.setUserId(sysTenantVo.getUserId());
			sysUser.setPhonenumber("");
			sysUser.setUserName(entity.getManagerName());
			sysUser.setNickName(entity.getName() + "管理员");
			userMapper.updateTenantAdminByUserId(sysUser);
		} else {
			// 根据自增规则处理租户ID
			String maxTenantId = baseMapper.getMaxTenantId();
			String lastNum = String.valueOf(Integer.parseInt(maxTenantId) + 1);
			int zLength = 6 - String.valueOf(Integer.parseInt(maxTenantId) + 1).length();
			maxTenantId = "";
			for (int index = 0; index < zLength; index++) {
				maxTenantId += "0";
			}
			maxTenantId += lastNum;
			entity.setTenantId(maxTenantId);
			entity.setDelFlag("0");
			// 根据添加时填写的租户信息添加租户部门和租户管理员
			SysDept sysDept = new SysDept();
			sysDept.setDeptName(entity.getName());
			sysDept.setStatus("0");
			sysDept.setPhone("");
			sysDept.setParentId(0l);
			sysDept.setAncestors("0");
			// sysDept.setLeader(entity.getContact());
			sysDept.setTenantId(entity.getTenantId());
			sysDept.setDeptType("dept");
			sysDept.setDeptCode("ROOT");
			sysDept.setOrderNum(0l);
			deptMapper.insert(sysDept);
			SysUser sysUser = new SysUser();
			sysUser.setPassword(BCrypt
					.hashpw(SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.tenant.password")));
			sysUser.setPhonenumber("");
			sysUser.setUserName(entity.getManagerName());
			sysUser.setNickName(entity.getName() + "管理员");
			sysUser.setStatus("0");
			sysUser.setDelFlag("0");
			sysUser.setTenantId(maxTenantId);
			sysUser.setTenantAdmin("1");
			sysUser.setSystemAdmin("0");
			sysUser.setDeptIds(new Long[] { sysDept.getDeptId() });
			sysUser.setUserType("sys_user");
			userMapper.insert(sysUser);
			
			//保存用户和部门关系
			SysUserDept userDept = new SysUserDept();
			userDept.setDeptId(sysDept.getDeptId());
			userDept.setTenantId(maxTenantId);
			userDept.setUserId(sysUser.getUserId());
			userDeptMapper.insert(userDept);
			
			entity.setUserId(sysUser.getUserId());
		}
	}

	private void initTenant(String tenantId) throws IOException, SQLException {
		// 获取租户初始化脚本
		InputStream is = this.getClass().getClassLoader().getResourceAsStream("db/tenantInit.sql");
		InputStreamReader isr = new InputStreamReader(is);
		BufferedReader br = new BufferedReader(isr);
		String data = null;
		List<String> sqls = new ArrayList<String>();
		while ((data = br.readLine()) != null) {
			sqls.add(data);
		}

		br.close();
		isr.close();
		is.close();

		// 执行初始化脚本
		for (String s : sqls) {
			if (StringUtils.isNotEmpty(s)) {
				String id = IdUtil.getSnowflake().nextIdStr();
				s = s.replaceAll("\\{id\\}", id);
				s = s.replaceAll("\\{tenantId\\}", "'" + tenantId + "'");

				// 去掉最后的;号
				s = s.substring(0, s.length() - 1);
				jdbcTemplate.execute(s);
			}
		}

		// 查询主租户的角色和角色关联关系，在子租户创建同样的角色和菜单关联关系。
		List<SysRole> roles = sysRoleMapper.selectList();
		List<SysRoleMenu> roleMenus = sysRoleMenuMapper.selectList();

		// 插入角色
		for (SysRole role : roles) {
			String roleId = IdUtil.getSnowflake().nextIdStr();
			String sql = "INSERT INTO `sys_role`(`ROLE_ID`, `ROLE_NAME`, `ROLE_KEY`, `ROLE_SORT`, `DATA_SCOPE`, `DRAFT_PERMISSION`, `CONTRACT_PERMISSION`, `DASHBOARD_PERMISSION`, `COLLAB_PERMISSION`, `LEDGER_PERMISSION`, `STAMP_PERMISSION`, `PLAN_PERMISSION`, `COMPARE_PERMISSION`, `PARTNER_PERMISSION`, `WORK_PERMISSION`,`MENU_CHECK_STRICTLY`, `DEPT_CHECK_STRICTLY`, `STATUS`, `DEL_FLAG`, `CREATE_BY`, `CREATE_TIME`, `UPDATE_BY`, `UPDATE_TIME`, `REMARK`, `TENANT_ID`) "
					+ "                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
			jdbcTemplate.update(sql, roleId, role.getRoleName(), role.getRoleKey(), role.getRoleSort(),
					role.getDataScope(), role.getDraftPermission(), role.getContractPermission(),
					role.getDashboardPermission(), role.getCollabPermission(),role.getLedgerPermission(),
					role.getStampPermission(),
					role.getPlanPermission(), role.getComparePermission(), role.getPartnerPermission(),role.getWorkPermission(),
					role.isMenuCheckStrictly(), role.isDeptCheckStrictly(), role.getStatus(), role.getDelFlag(),
					"system", new Date(), null, null, "", tenantId);
			// 插入角色菜单
			for (SysRoleMenu m : roleMenus) {
				if (m.getRoleId().equals(role.getRoleId())) {
					m.setRoleId(Long.valueOf(roleId));
					m.setTenantId(tenantId);
					String childSql = "INSERT INTO `sys_role_menu`(`ROLE_ID`, `MENU_ID`, `TENANT_ID`) VALUES (?, ?, ?);";
					jdbcTemplate.update(childSql, m.getRoleId(), m.getMenuId(), m.getTenantId());
				}
			}
		}

	}

	/**
	 * 批量删除租户管理
	 *
	 * @param ids 需要删除的租户管理主键
	 * @return 结果
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
	public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
		// 第一个租户不允许删除
		for (Long id : ids) {
			if ("1".equals(id.toString())) {
				throw new ServiceException("默认租户不允许删除");
			}
		}

		if (isValid) {
			// 删除租户需要删除租户下全部用户
			userMapper.updateBatchByTenantIds((List<Long>) ids);
		}
		return baseMapper.deleteBatchIds(ids) > 0;
	}
}
