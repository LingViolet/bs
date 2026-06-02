package com.uie.dao;

import com.uie.entity.XueshengxuefenEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.XueshengxuefenView;


/**
 * 学生学分
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:12
 */
public interface XueshengxuefenDao extends BaseMapper<XueshengxuefenEntity> {
	
	List<XueshengxuefenView> selectListView(@Param("ew") QueryWrapper<XueshengxuefenEntity> wrapper);

	List<XueshengxuefenView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<XueshengxuefenEntity> wrapper);
	
	XueshengxuefenView selectView(@Param("ew") QueryWrapper<XueshengxuefenEntity> wrapper);


}
