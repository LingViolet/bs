package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.XiangmufenleiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.XiangmufenleiView;


/**
 * 项目分类
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface XiangmufenleiService extends IService<XiangmufenleiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XiangmufenleiView> selectListView(QueryWrapper<XiangmufenleiEntity> wrapper);
   	
   	XiangmufenleiView selectView(@Param("ew") QueryWrapper<XiangmufenleiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<XiangmufenleiEntity> wrapper);
   	

}

