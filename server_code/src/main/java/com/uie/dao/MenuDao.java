package com.uie.dao;

import com.uie.entity.MenuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.MenuView;


/**
 * 菜单
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface MenuDao extends BaseMapper<MenuEntity> {
	
	List<MenuView> selectListView(@Param("ew") QueryWrapper<MenuEntity> wrapper);

	List<MenuView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<MenuEntity> wrapper);
	
	MenuView selectView(@Param("ew") QueryWrapper<MenuEntity> wrapper);


}
