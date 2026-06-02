package com.uie.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.uie.utils.PageUtils;
import com.uie.utils.Query;


import com.uie.dao.XueshengchengjiDao;
import com.uie.entity.XueshengchengjiEntity;
import com.uie.service.XueshengchengjiService;
import com.uie.entity.view.XueshengchengjiView;

@Service("xueshengchengjiService")
public class XueshengchengjiServiceImpl extends ServiceImpl<XueshengchengjiDao, XueshengchengjiEntity> implements XueshengchengjiService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XueshengchengjiEntity> page = baseMapper.selectPage(new Query<XueshengchengjiEntity>(params).getPage(),new QueryWrapper<XueshengchengjiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<XueshengchengjiEntity> wrapper) {
        Page<XueshengchengjiEntity> page = baseMapper.selectPage(new Query<XueshengchengjiEntity>(params).getPage(),wrapper);
        Page<XueshengchengjiView> pageVo = (Page<XueshengchengjiView>)page.convert(XueshengchengjiView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<XueshengchengjiView> selectListView(QueryWrapper<XueshengchengjiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XueshengchengjiView selectView(QueryWrapper<XueshengchengjiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
