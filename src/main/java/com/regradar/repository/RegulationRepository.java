package com.regradar.repository;
import java.util.List;
import com.regradar.model.Regulation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegulationRepository extends JpaRepository<Regulation, String> {

    // Kya source se dhundo? — "ZATCA" ya "MISA"
    List<Regulation> findBySource(String source);

    // Kya content hash already exist karta hai? — duplicate check ke liye
    boolean existsByContentHash(String contentHash);

    // Sector se dhundo — "FINTECH", "HEALTHCARE" etc
    List<Regulation> findBySector(String sector);

    // Source URL se duplicate check karo
    boolean existsBySourceUrl(String sourceUrl);

}
