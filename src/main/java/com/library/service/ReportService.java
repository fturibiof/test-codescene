package com.library.service;

import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Loan;

import java.util.Date;

/**
 * CODE SMELLS:
 * - Feature Envy : formatBookInfo() et isMemberEligibleForPromotion()
 *   accèdent massivement aux données d'autres classes
 * - Message Chain : loan.getMember().getAddress().getCity()
 * - Long Parameter List : generateFullReport() — 7 paramètres
 */
public class ReportService {

    /**
     * FEATURE ENVY — devrait être Book.getSummary()
     */
    public String formatBookInfo(Book book) {
        return book.getSummary();
    }

    /**
     * FEATURE ENVY — devrait être Member.isEligibleForPromotion()
     */
    public boolean isMemberEligibleForPromotion(Member member) {
        return member.isEligibleForPromotion();
    }

    /**
     * MESSAGE CHAIN — loan.getMember().getAddress().getCity()
     */
    public String getLoanMemberCity(Loan loan) {
        return loan.getMember().getAddress().getCity();
    }

    public String getLoanBookPublisherCountry(Loan loan) {
        return loan.getBook().getPublisher().getAddress().getCountry();
    }

    /**
     * LONG PARAMETER LIST — 7 paramètres
     * Refactoring : Introduce Parameter Object → ReportConfig
     */
    public String generateFullReport(
            String reportTitle,
            String reportAuthor,
            Date startDate,
            Date endDate,
            boolean includeInactiveMembers,
            boolean includeOutOfStockBooks,
            String outputFormat) {

        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(reportTitle).append(" ===\n");
        sb.append("Généré par: ").append(reportAuthor).append("\n");
        sb.append("Période: ").append(startDate).append(" → ").append(endDate).append("\n");
        sb.append("Membres inactifs inclus: ").append(includeInactiveMembers).append("\n");
        sb.append("Livres hors stock inclus: ").append(includeOutOfStockBooks).append("\n");
        sb.append("Format: ").append(outputFormat).append("\n");
        return sb.toString();
    }

    /**
     * LONG PARAMETER LIST — 8 paramètres
     * Refactoring : Introduce Parameter Object → BookDTO
     */
    public Book createBookFromForm(
            String id,
            String title,
            String author,
            String genre,
            String publisher,
            int year,
            double price,
            int initialStock) {

        Book book = new Book(id, title, author);
        book.setGenre(genre);
        book.setPublisher(new com.library.model.Publisher(publisher));
        book.setYear(year);
        book.setPrice(price);
        book.setStock(initialStock);
        return book;
    }
}