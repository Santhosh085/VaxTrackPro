package com.Santhoshkumar.vaccinebackend.modules.auth.security;

import com.Santhoshkumar.vaccinebackend.modules.identity.entity.TaiKhoan;
import com.Santhoshkumar.vaccinebackend.common.exception.AppException;
import com.Santhoshkumar.vaccinebackend.common.exception.ErrorCode;
import com.Santhoshkumar.vaccinebackend.modules.identity.repository.TaiKhoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Lớp cung cấp dịch vụ tìm kiếm thông tin tài khoản từ cơ sở dữ liệu.
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final TaiKhoanRepository taiKhoanRepository;

    /**
     * Tìm kiếm tài khoản dựa trên tên đăng nhập.
     */
    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        TaiKhoan taiKhoan = taiKhoanRepository.findByTenDangNhap(username)
                .orElseThrow(() -> new AppException(ErrorCode.UNAUTHENTICATED));

        return new CustomUserDetails(taiKhoan);
    }
}
