package com.uie.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.uie.utils.PageUtils;
import com.uie.utils.Query;


import com.uie.dao.XiangmufenleiDao;
import com.uie.entity.XiangmufenleiEntity;
import com.uie.service.XiangmufenleiService;
import com.uie.entity.view.XiangmufenleiView;

@Service("xiangmufenleiService")
public class XiangmufenleiServiceImpl extends ServiceImpl<XiangmufenleiDao, XiangmufenleiEntity> implements XiangmufenleiService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XiangmufenleiEntity> page = baseMapper.selectPage(new Query<XiangmufenleiEntity>(params).getPage(),new QueryWrapper<XiangmufenleiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<XiangmufenleiEntity> wrapper) {
        Page<XiangmufenleiEntity> page = baseMapper.selectPage(new Query<XiangmufenleiEntity>(params).getPage(),wrapper);
        Page<XiangmufenleiView> pageVo = (Page<XiangmufenleiView>)page.convert(XiangmufenleiView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<XiangmufenleiView> selectListView(QueryWrapper<XiangmufenleiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XiangmufenleiView selectView(QueryWrapper<XiangmufenleiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
