풀이 아이디어: 초등학교 세로셈 곱셈 원리를 활용해 자릿수별 곱을 구한 뒤, 리스트에 누적하고 마지막에 올림수(Carry)를 일괄 처리합니다.  
예외 처리: 두 문자열 중 하나라도 "0"인 경우, 연산 없이 즉시 "0"을 반환합니다.  
1차원 리스트 동적 누적: 이중 루프를 돌며 num1[i]와 num2[j]의 곱을 구하고, 리스트 s의 자릿수 위치(i + j)에 더해 넣습니다. 이때 리스트 크기가 부족하면 add(), 이미 생성된 위치면 set()을 이용해 공간을 동적으로 유지합니다.   
역순 순회 및 올림수(Carry) 계산: 리스트 s를 뒤에서부터 순회하며 (현재 값 + 올림수 t) % 10은 결과 문자열 맨 앞에 붙이고, / 10은 다음 자릿수로 이월할 올림수 t로 갱신합니다.   
최종 결과 완성: 루프가 끝난 후 남은 올림수 t가 존재하면 맨 앞에 붙여 최종 문자열을 반환합니다.  
시간 복잡도: O(N × M) 
공간 복잡도: O(N + M) 


<h2><a href="https://leetcode.com/problems/multiply-strings">Multiply Strings</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>Given two non-negative integers <code>num1</code> and <code>num2</code> represented as strings, return the product of <code>num1</code> and <code>num2</code>, also represented as a string.</p>

<p><strong>Note:</strong>&nbsp;You must not use any built-in BigInteger library or convert the inputs to integer directly.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<pre><strong>Input:</strong> num1 = "2", num2 = "3"
<strong>Output:</strong> "6"
</pre><p><strong class="example">Example 2:</strong></p>
<pre><strong>Input:</strong> num1 = "123", num2 = "456"
<strong>Output:</strong> "56088"
</pre>
<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= num1.length, num2.length &lt;= 200</code></li>
	<li><code>num1</code> and <code>num2</code> consist of digits only.</li>
	<li>Both <code>num1</code> and <code>num2</code>&nbsp;do not contain any leading zero, except the number <code>0</code> itself.</li>
</ul>
