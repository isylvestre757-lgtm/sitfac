package sn.cmu.sitfac.web.rest.util;
import java.util.*;

public class PagedResponse<T> {
private List<T> content;
private long totalElements;
private int totalPages;
private int size; // Nombre d'éléments par page


// Constructeurs, getters et setters

public PagedResponse(List<T> content, long totalElements, int totalPages,int size) {
    this.content = content;
    this.totalElements = totalElements;
    this.totalPages = totalPages;
    this.size = size; // Nombre d'éléments par page

}

// Getters et setters


public List<T> getContent() {
    return content;
}

public void setContent(List<T> content) {
    this.content = content;
}

public long getTotalElements() {
    return totalElements;
}

public void setTotalElements(long totalElements) {
    this.totalElements = totalElements;
}

public int getTotalPages() {
    return totalPages;
}

public void setTotalPages(int totalPages) {
    this.totalPages = totalPages;
}

public int getSize() {
    return size;
}

public void setSize(int size) {
    this.size = size;
}
}
