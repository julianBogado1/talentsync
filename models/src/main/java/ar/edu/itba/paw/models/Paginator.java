package ar.edu.itba.paw.models;


public class Paginator {
    private int limit;
    private int offset;
    private long page;

    public Paginator(int offset, int limit, long page) {
        this.limit = limit;
        this.offset = offset;
        this.page = page;
    }
    public int getLimit() {
        return limit;
    }
    public void setLimit(int limit) {
        this.limit = limit;
    }
    public int getOffset() {
        return offset;
    }
    public void setOffset(int offset) {
        this.offset = offset;
    }

    public long getPage(){
        return page;
    }

    public void setPage(long page){
        this.page = page;
    }

    public static Paginator validatePages(int page, int size) {
        return new Paginator(page > 0  ? (page -1)*size : 0, size > 0 ? size : 1, page>0? page : 1);
    }
    public static int computePaginatorTotalSize(long totalSize, int size){
        return (int) Math.ceil((double) totalSize / size);
    }
}
