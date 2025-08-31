package com.atguigu.crowd.mvc.config;

import java.io.IOException;


import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import com.atguigu.crowd.exception.LoginAcctAlreadyInUseException;
import com.atguigu.crowd.exception.LoginFailedException;
import com.atguigu.crowd.util.CrowdUtil;
import com.atguigu.crowd.util.ResultEntity;
import com.google.gson.Gson;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// @ControllerAdvice琛ㄧず褰撳墠绫绘槸涓�涓熀浜庢敞瑙ｇ殑寮傚父澶勭悊鍣ㄧ被
@ControllerAdvice
public class CrowdExceptionResolver {

	@ExceptionHandler(value = ArithmeticException.class)
	public ModelAndView resolveMathException(ArithmeticException exception, HttpServletRequest request,
			HttpServletResponse response) throws IOException {

		String viewName = "system-error";

		return commonResolve(viewName, exception, request, response);
	}

	@ExceptionHandler(value = NullPointerException.class)
	public ModelAndView resolveNullPointerException(NullPointerException exception, HttpServletRequest request,
			HttpServletResponse response) throws IOException {

		String viewName = "system-error";

		return commonResolve(viewName, exception, request, response);
	}

	// @ExceptionHandler灏嗕竴涓叿浣撶殑寮傚父绫诲瀷鍜屼竴涓柟娉曞叧鑱旇捣鏉�
	private ModelAndView commonResolve(

			// 寮傚父澶勭悊瀹屾垚鍚庤鍘荤殑椤甸潰
			String viewName,

			// 瀹為檯鎹曡幏鍒扮殑寮傚父绫诲瀷
			Exception exception,

			// 褰撳墠璇锋眰瀵硅薄
			HttpServletRequest request,

			// 褰撳墠鍝嶅簲瀵硅薄
			HttpServletResponse response) throws IOException {

		// 1.鍒ゆ柇褰撳墠璇锋眰绫诲瀷
		boolean judgeResult = CrowdUtil.judgeRequestType(request);

		// 2.濡傛灉鏄疉jax璇锋眰
		if (judgeResult) {

			// 3.鍒涘缓ResultEntity瀵硅薄
			ResultEntity<Object> resultEntity = ResultEntity.failed(exception.getMessage());

			// 4.鍒涘缓Gson瀵硅薄
			Gson gson = new Gson();

			// 5.灏哛esultEntity瀵硅薄杞崲涓篔SON瀛楃涓�
			String json = gson.toJson(resultEntity);

			// 6.灏咼SON瀛楃涓蹭綔涓哄搷搴斾綋杩斿洖缁欐祻瑙堝櫒
			response.getWriter().write(json);

			// 7.鐢变簬涓婇潰宸茬粡閫氳繃鍘熺敓鐨剅esponse瀵硅薄杩斿洖浜嗗搷搴旓紝鎵�浠ヤ笉鎻愪緵ModelAndView瀵硅薄
			return null;
		}

		// 8.濡傛灉涓嶆槸Ajax璇锋眰鍒欏垱寤篗odelAndView瀵硅薄
		ModelAndView modelAndView = new ModelAndView();

		// 9.灏咵xception瀵硅薄瀛樺叆妯″瀷
		modelAndView.addObject("exception", exception);

		// 10.璁剧疆瀵瑰簲鐨勮鍥惧悕绉�
		modelAndView.setViewName(viewName);

		// 11.杩斿洖modelAndView瀵硅薄
		return modelAndView;
	}
	
	@ExceptionHandler(value = LoginFailedException.class)
	public ModelAndView resovleLoginFailedException(LoginFailedException exception, HttpServletRequest request,
			HttpServletResponse response) throws IOException {
		String viewName = "admin-login";
		
		return commonResolve(viewName, exception, request, response);

	}
	
	public ModelAndView resolveLoginAcctAlreadyInUseException(
			LoginAcctAlreadyInUseException exception,
			HttpServletRequest request,
			HttpServletResponse response
			) throws IOException {
		
		String viewName = "admin-add";
		return commonResolve(viewName, exception, request, response);
		
		
	}
}
