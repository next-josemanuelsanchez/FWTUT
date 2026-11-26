package es.iam.fwtut.rsp.dominio.monitor;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import es.iam.fwtut.rsp.dominio.monitor.Checks;
import es.iam.fwtut.rsp.dominio.monitor.CheckDTO;
import java.util.List;
import java.util.ArrayList;

public class ChecksTest {
	
	@Test
	public void getChecksTest()  {
		Checks checks=new Checks();
		List<CheckDTO> list=new ArrayList<CheckDTO>();
		CheckDTO dto=new CheckDTO();
		list.add(dto);
		checks.setChecks(list);
		List<CheckDTO> otherList = checks.getChecks();
		assertEquals(list,otherList);
	}
	
	@Test
	public void checkDTOTest()  {
		CheckDTO dto=new CheckDTO();
		dto.setCode("Code");
		dto.setMessage("Message");
		dto.setResult(1);
		assertEquals("Code",dto.getCode());
		assertEquals("Message",dto.getMessage());
		assertEquals(1,dto.getResult());
	}
}