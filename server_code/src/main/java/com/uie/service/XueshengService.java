package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.XueshengEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.XueshengView;


/**
 * 学生
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface XueshengService extends IService<XueshengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XueshengView> selectListView(QueryWrapper<XueshengEntity> wrapper);
   	
   	XueshengView selectView(@Param("ew") QueryWrapper<XueshengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<XueshengEntity> wrapper);
   	

}

