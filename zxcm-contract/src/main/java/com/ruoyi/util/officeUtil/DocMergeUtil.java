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

package com.ruoyi.util.officeUtil;

import java.util.ArrayList;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;

import com.ruoyi.common.utils.StringUtils;

public class DocMergeUtil {

    /**
     * 从html格式中获取所有的文字内容
     * 
     * @param content html格式内容
     * @return 解析结果
     */
    public static List<DocContent> parseHTML(String content) {
        Document doc = Jsoup.parse(content);
        List<DocContent> contents = new ArrayList<DocContent>();
        DocMergeUtil.recursionParse(doc, contents);
        return contents;
    }

    /**
     * 递归解析树形结构
     * 
     * @param node 当前节点
     * @param contents 返回的解析结果
     */
    public static void recursionParse(Node node, List<DocContent> contents) {
        List<org.jsoup.nodes.Node> children = node.childNodes();
        for (org.jsoup.nodes.Node child : children) {
            DocContent current = new DocContent();
            if (child.nodeName().equals("input")) {
                String value = child.attr("value");
                if (StringUtils.isEmpty(value)) {
                    value = "    ";
                }
                current.setUnderline(true);
                current.setText(value);
                contents.add(current);
            } else if (child instanceof TextNode) {
                String value = ((TextNode)child).text();
                if (StringUtils.isEmpty(value)) {
                    value = "";
                }
                current.setUnderline(false);
                current.setText(value);
                contents.add(current);
            } else {
                DocMergeUtil.recursionParse(child, contents);
            }
        }
    }
}
