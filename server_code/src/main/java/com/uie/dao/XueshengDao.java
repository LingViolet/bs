package com.uie.dao;

import com.uie.entity.XueshengEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.XueshengView;


/**
 * 学生
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface XueshengDao extends BaseMapper<XueshengEntity> {
	
	List<XueshengView> selectListView(@Param("ew") QueryWrapper<XueshengEntity> wrapper);

	List<XueshengView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<XueshengEntity> wrapper);
	
	XueshengView selectView(@Param("ew") QueryWrapper<XueshengEntity> wrapper);


}
