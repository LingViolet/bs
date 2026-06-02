package com.uie.dao;

import com.uie.entity.CuowufankuiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.CuowufankuiView;


/**
 * 错误反馈
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface CuowufankuiDao extends BaseMapper<CuowufankuiEntity> {
	
	List<CuowufankuiView> selectListView(@Param("ew") QueryWrapper<CuowufankuiEntity> wrapper);

	List<CuowufankuiView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<CuowufankuiEntity> wrapper);
	
	CuowufankuiView selectView(@Param("ew") QueryWrapper<CuowufankuiEntity> wrapper);


}
