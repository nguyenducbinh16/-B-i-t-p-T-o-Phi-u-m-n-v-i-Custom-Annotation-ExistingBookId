package com.recruitpro.service.impl;

import com.recruitpro.dto.BorrowCreateDTO;
import com.recruitpro.entity.Borrow;
import com.recruitpro.repository.BorrowRepository;
import com.recruitpro.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    @Override
    public Borrow createBorrow(BorrowCreateDTO dto) {
        // LƯU Ý: Code ở đây sẽ KHÔNG BAO GIỜ chạy nếu bookId không tồn tại
        // Vì validation đã chặn từ tầng Controller

        Borrow borrow = new Borrow();
        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        return borrowRepository.save(borrow);
    }
}