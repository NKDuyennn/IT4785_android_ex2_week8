package com.example.numberlist

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextNumber: EditText
    private lateinit var checkBoxEven: CheckBox
    private lateinit var checkBoxOdd: CheckBox
    private lateinit var checkBoxPrime: CheckBox
    private lateinit var checkBoxPerfect: CheckBox
    private lateinit var checkBoxSquare: CheckBox
    private lateinit var checkBoxFibonacci: CheckBox
    private lateinit var listView: ListView
    private lateinit var textViewEmpty: TextView

    private val checkBoxes: MutableList<CheckBox> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextNumber = findViewById(R.id.editTextNumber)
        checkBoxEven = findViewById(R.id.checkBoxEven)
        checkBoxOdd = findViewById(R.id.checkBoxOdd)
        checkBoxPrime = findViewById(R.id.checkBoxPrime)
        checkBoxPerfect = findViewById(R.id.checkBoxPerfect)
        checkBoxSquare = findViewById(R.id.checkBoxSquare)
        checkBoxFibonacci = findViewById(R.id.checkBoxFibonacci)
        listView = findViewById(R.id.listView)
        textViewEmpty = findViewById(R.id.textViewEmpty)

        // Thêm tất cả checkbox vào danh sách
        checkBoxes.add(checkBoxEven)
        checkBoxes.add(checkBoxOdd)
        checkBoxes.add(checkBoxPrime)
        checkBoxes.add(checkBoxPerfect)
        checkBoxes.add(checkBoxSquare)
        checkBoxes.add(checkBoxFibonacci)

        // Mặc định chọn số chẵn
        checkBoxEven.isChecked = true

        editTextNumber.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                updateList()
            }
        })

        // Lắng nghe sự kiện thay đổi cho tất cả checkbox
        // Sử dụng setOnClickListener thay vì setOnCheckedChangeListener để tránh lỗi
        checkBoxes.forEach { checkBox ->
            checkBox.setOnClickListener {
                // Khi một checkbox được click, bỏ chọn tất cả các checkbox khác
                if (checkBox.isChecked) {
                    checkBoxes.forEach { otherCheckBox ->
                        if (otherCheckBox != checkBox) {
                            otherCheckBox.isChecked = false
                        }
                    }
                }
                updateList()
            }
        }

        // Cập nhật danh sách lần đầu
        updateList()
    }

    private fun updateList() {
        val inputText = editTextNumber.text.toString()
        if (inputText.isEmpty()) {
            showEmptyMessage("Vui lòng nhập số")
            return
        }

        val limit = inputText.toIntOrNull()
        if (limit == null || limit < 1) {
            showEmptyMessage("Vui lòng nhập số nguyên dương")
            return
        }

        // Kiểm tra xem có checkbox nào được chọn không
        val anyChecked = checkBoxes.any { it.isChecked }

        if (!anyChecked) {
            showEmptyMessage("Vui lòng chọn ít nhất một loại số")
            return
        }

        // Lấy tất cả các số từ 1 đến limit-1
        val allNumbers = (1 until limit).toList()

        // Lọc các số theo điều kiện được chọn
        val filteredNumbers = allNumbers.filter { number ->
            when {
                checkBoxEven.isChecked -> isEven(number)
                checkBoxOdd.isChecked -> isOdd(number)
                checkBoxPrime.isChecked -> isPrime(number)
                checkBoxPerfect.isChecked -> isPerfect(number)
                checkBoxSquare.isChecked -> isSquare(number)
                checkBoxFibonacci.isChecked -> isFibonacci(number)
                else -> false
            }
        }.sorted()

        if (filteredNumbers.isEmpty()) {
            showEmptyMessage("Không có số nào thỏa mãn")
        } else {
            showList(filteredNumbers)
        }
    }

    private fun showList(numbers: List<Int>) {
        textViewEmpty.visibility = View.GONE
        listView.visibility = View.VISIBLE

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            numbers
        )
        listView.adapter = adapter
    }

    private fun showEmptyMessage(message: String) {
        listView.visibility = View.GONE
        textViewEmpty.visibility = View.VISIBLE
        textViewEmpty.text = message
    }

    private fun isEven(n: Int): Boolean = n % 2 == 0

    private fun isOdd(n: Int): Boolean = n % 2 != 0

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        if (n == 2) return true
        if (n % 2 == 0) return false

        var i = 3
        while (i * i <= n) {
            if (n % i == 0) return false
            i += 2
        }
        return true
    }

    private fun isPerfect(n: Int): Boolean {
        if (n < 2) return false
        var sum = 1
        var i = 2
        while (i * i <= n) {
            if (n % i == 0) {
                sum += i
                if (i * i != n) {
                    sum += n / i
                }
            }
            i++
        }
        return sum == n
    }

    private fun isSquare(n: Int): Boolean {
        if (n < 1) return false
        val sqrt = Math.sqrt(n.toDouble()).toInt()
        return sqrt * sqrt == n
    }

    private fun isFibonacci(n: Int): Boolean {
        if (n < 1) return false
        var a = 1
        var b = 1

        if (n == 1) return true

        while (b < n) {
            val temp = a + b
            a = b
            b = temp
        }

        return b == n
    }
}