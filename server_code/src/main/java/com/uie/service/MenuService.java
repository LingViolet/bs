package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.MenuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.MenuView;


/**
 * 菜单
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface MenuService extends IService<MenuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<MenuView> selectListView(QueryWrapper<MenuEntity> wrapper);
   	
   	MenuView selectView(@Param("ew") QueryWrapper<MenuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<MenuEntity> wrapper);
   	

}

