package org.myapp.expenseManager.mapper;
import org.modelmapper.ModelMapper;
import org.myapp.expenseManager.dto.ExpenseResponseDto;
import org.myapp.expenseManager.entity.Expense;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.typeMap(Expense.class, ExpenseResponseDto.class)
                .addMapping(src -> src.getUser().getId(), ExpenseResponseDto::setUserId);

        return modelMapper;
    }
}
