package com.atguigu.spzx.manager.util;


import com.atguigu.spzx.model.entity.system.SysMenu;

import java.util.ArrayList;
import java.util.List;

//封装树形菜单数据
public class MenuHelper {
        /**
         * 使用递归方法建菜单
         * @param sysMenuList
         * @return
         */
        public static List<SysMenu> buildTree(List<SysMenu> sysMenuList) {
            List<SysMenu> trees = new ArrayList<>();
            for (SysMenu sysMenu : sysMenuList) {
                //找到递归操作的入口，第一层的菜单
                //条件：parent_id = 0
                if (sysMenu.getParentId().longValue() == 0) {
                    //根据第一层，找下层数据，使用递归完成
                    //写方法实现找下层过程
                    // 方法里面2个参数，第一个参数是当前菜单，第二个参数是所有菜单集合
                    trees.add(findChildren(sysMenu,sysMenuList));
                }
            }
            return trees;
        }
        /**
         * 递归查找子节点
         * @param treeNodes
         * @return
         */
        public static SysMenu findChildren(SysMenu sysMenu, List<SysMenu> treeNodes) {
            //SYsMenu有属性private List<SysMenu> children;封装下一层数据
            sysMenu.setChildren(new ArrayList<SysMenu>());
            //递归查询
            //sysMenu的id的值和子节点的parent_id的值一致，就是子节点
            for (SysMenu it : treeNodes) {
                //判断：sysMenu的id的值和子节点的parent_id的值一致，就是子节点
                if(sysMenu.getId().longValue() == it.getParentId().longValue()) {
                    //if (sysMenu.getChildren() == null) {
                    //    sysMenu.setChildren(new ArrayList<>());
                    //}
                    sysMenu.getChildren().add(findChildren(it,treeNodes));
                }
            }
            return sysMenu;
        }
}
