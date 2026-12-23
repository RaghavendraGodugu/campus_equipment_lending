package edu.sst.campusequipmentlending.dto;

import java.util.List;
import java.util.Objects;

public class LendingDeskProfilePageResponse {

    private List<LendingDeskProfileResponse> content;
    private int page;
    private int size;
    private long totalElements;
    private int totalPages;
    private boolean first;
    private boolean last;

    public List<LendingDeskProfileResponse> getContent() { return content; }

    public void setContent(List<LendingDeskProfileResponse> content) { this.content = content; }

    public int getPage() { return page; }

    public void setPage(int page) { this.page = page; }

    public int getSize() { return size; }

    public void setSize(int size) { this.size = size; }

    public long getTotalElements() { return totalElements; }

    public void setTotalElements(long totalElements) { this.totalElements = totalElements; }

    public int getTotalPages() { return totalPages; }

    public void setTotalPages(int totalPages) { this.totalPages = totalPages; }

    public boolean isFirst() { return first; }

    public void setFirst(boolean first) { this.first = first; }

    public boolean isLast() { return last; }

    public void setLast(boolean last) { this.last = last; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != getClass()) return false;
        LendingDeskProfilePageResponse that = (LendingDeskProfilePageResponse) o;
        return page == that.page &&
                size == that.size &&
                totalElements == that.totalElements &&
                totalPages == that.totalPages &&
                first == that.first &&
                last == that.last &&
                Objects.equals(content, that.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, size, totalElements, totalPages, first, last, content);
    }
}