package com.wzy.mall.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wzy.common.utils.PageUtils;
import com.wzy.mall.member.entity.MemberEntity;
import com.wzy.mall.member.exception.PhoneExsitExecption;
import com.wzy.mall.member.exception.UsernameExsitException;
import com.wzy.mall.member.vo.MemberLoginVO;
import com.wzy.mall.member.vo.MemberReigerVO;
import com.wzy.mall.member.vo.SocialUser;

import java.util.Map;

/**
 * 会员
 *
 * @author dpb
 * @email dengpbs@163.com
 * @date 2021-11-24 19:47:00
 */
public interface MemberService extends IService<MemberEntity> {

    PageUtils queryPage(Map<String, Object> params);

    void register(MemberReigerVO vo) throws PhoneExsitExecption, UsernameExsitException;

    MemberEntity login(MemberLoginVO vo);

    /**
     * 社交登录
     * @param vo
     * @return
     */
    MemberEntity login(SocialUser vo);
}

