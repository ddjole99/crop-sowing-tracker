package rs.ac.bg.fon.polj_gazdinstvo_spring.mapper;

public interface DtoEntityMapper<T, E> {

    T toDto(E e);

    E toEntity(T t);
}
