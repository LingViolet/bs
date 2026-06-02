package com.uie.dao;

import com.uie.entity.XiangmufenleiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.XiangmufenleiView;


/**
 * 项目分类
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface XiangmufenleiDao extends BaseMapper<XiangmufenleiEntity> {
	
	List<XiangmufenleiView> selectListView(@Param("ew") QueryWrapper<XiangmufenleiEntity> wrapper);

	List<XiangmufenleiView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<XiangmufenleiEntity> wrapper);
	
	XiangmufenleiView selectView(@Param("ew") QueryWrapper<XiangmufenleiEntity> wrapper);


}
