package com.MAMA.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.MAMA.Models.Wallet;

public interface WalletRepo extends JpaRepository<Wallet, Long> {

	Optional<Wallet> findByUserId(Long userId);

	@Query(value = "SELECT w.balance, t.transaction_id, t.amount, t.transaction_type, t.transaction_date "
			+ "FROM Wallet w LEFT JOIN WalletTransactions t ON w.user_id = t.user_id "
			+ "WHERE w.user_id = :userId", nativeQuery = true)
	List<Object[]> findWalletAndTransactionsByUserId(@Param("userId") Long userId);

	@Modifying
	@Query(value = "DELETE FROM wallet WHERE user_id = :userId", nativeQuery = true)
	void deleteByUserId(@Param("userId") Long userId);

}
