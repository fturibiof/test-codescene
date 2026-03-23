package com.library.util;

import com.library.model.Book;
import com.library.model.Address;
import java.util.ArrayList;
import java.util.List;

/**
 * CODE SMELLS:
 * - Data Clump : street/city/postalCode/country voyagent toujours ensemble
 * - Speculative Generality : AbstractSearchStrategy, SearchFilter jamais utilisés
 */
public class SearchUtils {

    // ===== DATA CLUMP =====
    // Ces 4 paramètres devraient être un objet Address

    public static String formatAddress(Address address) {
        return address.getStreet() + ", " + address.getCity() + " " + address.getPostalCode() + ", " + address.getCountry();
    }

    public static boolean isValidAddress(Address address) {
        return address.getStreet() != null && !address.getStreet().isEmpty()
                && address.getCity() != null && !address.getCity().isEmpty()
                && address.getPostalCode() != null && address.getPostalCode().matches("\\d{5}")
                && address.getCountry() != null && !address.getCountry().isEmpty();
    }

    public static String getAddressRegion(Address address) {
        if ("CA".equals(address.getCountry())) {
            return "Canada - " + (address.getPostalCode().startsWith("H") ? "Québec" : "Autre");
        }
        return address.getCountry() + " - " + address.getCity();
    }

    public static double calculateDeliveryFee(Address address) {
        if ("CA".equals(address.getCountry())) return 5.99;
        if ("US".equals(address.getCountry())) return 12.99;
        return 25.99;
    }


    // ===== SPECULATIVE GENERALITY =====
    // Abstractions créées "pour le futur" — jamais utilisées

    /** Jamais instancié. Créé pour "le système de plugins futur". */
    public abstract static class AbstractSearchStrategy<T> {
        public abstract List<T> search(List<T> items, String query);
        public abstract List<T> searchWithFilters(List<T> items, String query,
                                                  SearchFilter<T> filter);
        public abstract void doPerformSearch(List<T> context);
    }

    /** Jamais utilisé. Interface trop générique. */
    public interface SearchFilter<T> {
        boolean matches(T item);
        SearchFilter<T> and(SearchFilter<T> other);
        SearchFilter<T> or(SearchFilter<T> other);
        SearchFilter<T> negate();
    }

    /** Classe abstraite ne faisant presque rien. */
    public abstract static class BaseBookSearchStrategy
            extends AbstractSearchStrategy<Book> {

        @Override
        public List<Book> searchWithFilters(List<Book> items, String query,
                                            SearchFilter<Book> filter) {
            List<Book> results = search(items, query);
            List<Book> filtered = new ArrayList<>();
            for (Book b : results) {
                if (filter.matches(b)) filtered.add(b);
            }
            return filtered;
        }

        @Override
        public void doPerformSearch(List<Book> context) {
            // Délégation inutile
        }
    }

    /**
     * Paramètres inutilement génériques — advancedMode, sortField, maxResults
     * jamais utilisés différemment en pratique.
     */
    public static List<Book> simpleSearch(List<Book> books, String query,
                                          boolean advancedMode, int maxResults,
                                          String sortField, boolean caseSensitive) {
        List<Book> result = new ArrayList<>();
        String q = caseSensitive ? query : query.toLowerCase();
        for (Book b : books) {
            String title = caseSensitive ? b.getTitle() : b.getTitle().toLowerCase();
            if (title.contains(q)) result.add(b);
        }
        return result;
    }
}