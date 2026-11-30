package com.dominik.backend.energymix;

import com.dominik.backend.energymix.dto.EnergyMixResponse;
import com.dominik.backend.energymix.nesoapi.GenerationResponse;
import com.dominik.backend.energymix.nesoapi.NESORestClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class EnergyMixServiceTest {
    @Mock
    private NESORestClient restClientMock;
    @Mock
    private EnergyMixCalculator calculatorMock;
    private static final ZoneId UK_ZONE = ZoneId.of("Europe/London");
    @InjectMocks
    private EnergyMixService service;
    private GenerationResponse apiRepsonseMock;

    @BeforeEach
    public void setUp(){
        ReflectionTestUtils.setField(service, "ukZone",UK_ZONE);
        ObjectMapper objectMapper = new ObjectMapper();
        File jsonExample = new File("src/test/java/com/dominik/backend/energymix/example.json");
        apiRepsonseMock = objectMapper.readValue(jsonExample, GenerationResponse.class);

    }

    @Test
    public void getEnergyMixForThreeDays_ValidApiResponse_ReturnsThreeDays(){

        LocalDate date = LocalDate.now(UK_ZONE);

        when(restClientMock.getGenerationMixTo(date.plusDays(3))).thenReturn(apiRepsonseMock);
        when(calculatorMock.calculateDailyEnergyMix(any(), any()))
                .thenAnswer(inv -> new EnergyMixResponse(inv.getArgument(0), List.of(), 0.0));

        List<EnergyMixResponse> result = service.getEnergyMixForThreeDays();

        assertThat(result).extracting(EnergyMixResponse::day)
                .containsExactly(date, date.plusDays(1), date.plusDays(2));
        verify(restClientMock).getGenerationMixTo(date.plusDays(3));
    }
    @Test
    public void getEnergyMixForThreeDays_NullResponseData_ThrowsIllegalStateException(){
        GenerationResponse nullResponse = new GenerationResponse(null);
        when(restClientMock.getGenerationMixTo(any(LocalDate.class))).thenReturn(nullResponse);

        assertThatThrownBy(() -> service.getEnergyMixForThreeDays())
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Failed to read data from api");
    }
}