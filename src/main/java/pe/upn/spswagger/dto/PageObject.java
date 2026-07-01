package pe.upn.spswagger.dto;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Objeto generico de paginacion")
public class PageObject<T> {

    @Schema(description = "Lista de elementos de la pagina actual")
    private List<T> content;

    @Schema(description = "Numero de pagina actual (empezando en 0)", example = "0")
    private int page;

    @Schema(description = "Cantidad de elementos por pagina", example = "10")
    private int size;

    @Schema(description = "Total de elementos en toda la coleccion", example = "100")
    private long totalElements;

    @Schema(description = "Total de paginas disponibles", example = "10")
    private int totalPages;

    @Schema(description = "Indica si es la primera pagina", example = "true")
    private boolean first;

    @Schema(description = "Indica si es la ultima pagina", example = "false")
    private boolean last;

    public PageObject() {
    }

    public PageObject(List<T> content, int page, int size, long totalElements, int totalPages, boolean first, boolean last) {
        this.content = content;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.first = first;
        this.last = last;
    }

    public List<T> getContent() {
        return content;
    }

    public void setContent(List<T> content) {
        this.content = content;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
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

    public boolean isFirst() {
        return first;
    }

    public void setFirst(boolean first) {
        this.first = first;
    }

    public boolean isLast() {
        return last;
    }

    public void setLast(boolean last) {
        this.last = last;
    }
}