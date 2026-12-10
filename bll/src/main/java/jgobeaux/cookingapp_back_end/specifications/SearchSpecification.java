package jgobeaux.cookingapp_back_end.specifications;

import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface SearchSpecification {


    private static <T> Specification<T> search(SearchParam<T> searchParam) {
        return (root, query, cb) -> switch (searchParam.getOperator()) {

            case EQ -> cb.equal(
                    cb.lower(root.get(searchParam.getField())),
                    searchParam.getValue().toString().toLowerCase()
            );
            // SQL: WHERE LOWER(field) = LOWER(value)

            case NE -> cb.notEqual(
                    cb.lower(root.get(searchParam.getField())),
                    searchParam.getValue().toString().toLowerCase()
            );

            case GT -> {
                try {
                    Number number = new BigDecimal(searchParam.getValue().toString());
                    yield cb.gt(root.get(searchParam.getField()), number);
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Value must be a number");
                }
            }
            // SQL: WHERE field > value

            case GTE -> {
                try {
                    Number number = new BigDecimal(searchParam.getValue().toString());
                    yield cb.ge(root.get(searchParam.getField()), number);
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Value must be a number");
                }
            }
            // SQL: WHERE field >= value

            case LT -> {
                try {
                    Number number = new BigDecimal(searchParam.getValue().toString());
                    yield cb.lt(root.get(searchParam.getField()), number);
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Value must be a number");
                }
            }
            // SQL: WHERE field < value

            case LTE -> {
                try {
                    Number number = new BigDecimal(searchParam.getValue().toString());
                    yield cb.le(root.get(searchParam.getField()), number);
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Value must be a number");
                }
            }
            // SQL: WHERE field <= value

            case START -> cb.like(
                    cb.lower(root.get(searchParam.getField())),
                    searchParam.getValue().toString().toLowerCase() + "%"
            );
            // SQL: WHERE LOWER(field) LIKE LOWER(value)%

            case END -> cb.like(
                    cb.lower(root.get(searchParam.getField())),
                    "%" + searchParam.getValue().toString().toLowerCase()
            );
            // SQL: WHERE LOWER(field) LIKE %LOWER(value)

            case CONTAINS -> cb.like(
                    cb.lower(root.get(searchParam.getField())),
                    "%" + searchParam.getValue().toString().toLowerCase() + "%"
            );
            // SQL: WHERE LOWER(field) LIKE %LOWER(value)%

            case IN -> root.get(searchParam.getField())
                    .in(((String)searchParam.getValue()).split(","));
            // SQL: WHERE field IN (val1, val2, val3)

            case NIN -> cb.not(root.get(searchParam.getField()))
                    .in(((String)searchParam.getValue()).split(","));
            // SQL: WHERE field NOT IN (val1, val2, val3)
        };
    }


    static <T> List<Specification<T>> search(Map<String, String> params) {
        List<SearchParam<T>> searchParams = SearchParam.create(params);
        return searchParams.stream()
                .map(SearchSpecification::search)
                .toList();
    }

}
