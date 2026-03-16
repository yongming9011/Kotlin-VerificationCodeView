package com.zhangym.customview

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.View
import com.zhangym.R
import java.util.Random

/**
 * 验证码控件
 * Created by zhangyongming on 2017/1/14.
 */
class VerificationCodeView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    /**
     * 验证码文本
     */
    var verificationText: String? = null
        set(value) {
            if (field.isNullOrEmpty()) {
                isNeedRequestLayout = true
            }
            field = value
            if (isNeedRequestLayout) {
                this.requestLayout()
                isNeedRequestLayout = false
            }
            postInvalidate()
        }

    /**
     * 验证码文本的颜色,默认为黑色
     */
    var textColor: Int = Color.BLACK
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 验证码文本大小，默认为16
     */
    var textSize: Int = 16
        set(value) {
            field = value
            requestLayout()
            postInvalidate()
        }

    /**
     * 是否有下划线
     */
    var isUnderLine: Boolean = false
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 文本是否为粗体
     */
    var isTextBold: Boolean = false
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 文本的倾斜度，正数为左斜，负数为右斜，默认0f
     */
    var textSkewX: Float = 0f
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 文字宽度
     */
    var strokeWidth: Float = 0f
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 是否显示干扰线条，默认true
     */
    var isShowInterferenceLines: Boolean = true
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 干扰线条的数量,默认10条
     */
    var interferenceLinesCount: Int = 10
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 干扰线条的宽度，默认3
     */
    var interferenceLinesWidth: Float = 3f
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 是否显示干扰圆点，默认为true
     */
    var isShowInterferenceCircles: Boolean = true
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 干扰圆点的数量，默认100个
     */
    var interferenceCirclesCount: Int = 100
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 干扰圆点的半径，默认为5
     */
    var interferenceCirclesRadius: Float = 5f
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 验证码的背景色
     */
    var verificationCodeBackground: Int = Color.GRAY
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 干扰圆点的颜色是否随机，如果手动设置了interferenceCirclesColor的值，该值为false
     */
    var isCircleColorRandom: Boolean = true
        set(value) {
            field = value
            postInvalidate()
        }

    /**
     * 干扰线的颜色是否随机，如果手动设置了interferenceLinesColor的值，该值为false
     */
    var isLineColorRandom: Boolean = true
        set(value) {
            field = value
            postInvalidate()
        }

    // 私有变量
    private var mInterferenceLinesColor: Int = Color.BLACK
    private var mInterferenceCirclesColor: Int = Color.BLACK
    private val mPaint: Paint = Paint()
    private val mRandom: Random = Random()
    private val mTextRect: Rect = Rect()
    private var isNeedRequestLayout: Boolean = false

    /**
     * 获取干扰线条颜色
     */
    fun getInterferenceLinesColor(): Int = mInterferenceLinesColor

    /**
     * 设置干扰线条颜色
     * @param color 干扰线条的颜色
     */
    fun setInterferenceLinesColor(color: Int) {
        isLineColorRandom = false
        mInterferenceLinesColor = color
        postInvalidate()
    }

    /**
     * 获取干扰圆点颜色
     */
    fun getInterferenceCirclesColor(): Int = mInterferenceCirclesColor

    /**
     * 设置干扰圆点颜色
     * @param color 干扰圆点的颜色
     */
    fun setInterferenceCirclesColor(color: Int) {
        isCircleColorRandom = false
        mInterferenceCirclesColor = color
        postInvalidate()
    }

    init {
        val typedArray = context.theme.obtainStyledAttributes(attrs, R.styleable.VerificationCodeView, 0, 0)
        try {
            verificationText = typedArray.getString(R.styleable.VerificationCodeView_verificationText)
            isUnderLine = typedArray.getBoolean(R.styleable.VerificationCodeView_isUnderLine, false)
            isTextBold = typedArray.getBoolean(R.styleable.VerificationCodeView_isTextBold, false)
            strokeWidth = typedArray.getFloat(R.styleable.VerificationCodeView_strokeWidth, 0f)
            textColor = typedArray.getColor(R.styleable.VerificationCodeView_textColor, Color.BLACK)
            textSize = typedArray.getDimensionPixelSize(R.styleable.VerificationCodeView_textSize, 16)
            textSkewX = typedArray.getFloat(R.styleable.VerificationCodeView_textSkewX, 0f)
            isShowInterferenceCircles = typedArray.getBoolean(R.styleable.VerificationCodeView_isShowInterferenceCircles, true)
            
            val circlesColor = typedArray.getColor(R.styleable.VerificationCodeView_interferenceCirclesColor, Color.BLACK)
            if (typedArray.hasValue(R.styleable.VerificationCodeView_interferenceCirclesColor)) {
                isCircleColorRandom = false
                mInterferenceCirclesColor = circlesColor
            }
            
            interferenceCirclesRadius = typedArray.getFloat(R.styleable.VerificationCodeView_interferenceCirclesRadius, 5f)
            interferenceCirclesCount = typedArray.getInt(R.styleable.VerificationCodeView_interferenceCirclesCount, 100)
            isShowInterferenceLines = typedArray.getBoolean(R.styleable.VerificationCodeView_isShowInterferenceLines, true)
            
            val linesColor = typedArray.getColor(R.styleable.VerificationCodeView_interferenceLinesColor, Color.BLACK)
            if (typedArray.hasValue(R.styleable.VerificationCodeView_interferenceLinesColor)) {
                isLineColorRandom = false
                mInterferenceLinesColor = linesColor
            }
            
            interferenceLinesCount = typedArray.getInt(R.styleable.VerificationCodeView_interferenceLinesCount, 10)
            interferenceLinesWidth = typedArray.getFloat(R.styleable.VerificationCodeView_interferenceLinesWidth, 3f)
            verificationCodeBackground = typedArray.getColor(R.styleable.VerificationCodeView_verificationCodeBackground, Color.GRAY)
        } finally {
            typedArray.recycle()
        }
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val widthMode = MeasureSpec.getMode(widthMeasureSpec)
        val heightMode = MeasureSpec.getMode(heightMeasureSpec)
        val widthSize = MeasureSpec.getSize(widthMeasureSpec)
        val heightSize = MeasureSpec.getSize(heightMeasureSpec)

        // 设置文本大小,此处设置是为了精确测量text的绘制区域
        mPaint.textSize = textSize.toFloat()

        val width: Int
        val height: Int

        if (widthMode == MeasureSpec.EXACTLY) {
            width = widthSize
        } else if (!verificationText.isNullOrEmpty()) {
            // 如果设置了文本，则根据文本的大小确定绘制文本的宽度区域
            mPaint.getTextBounds(verificationText, 0, verificationText!!.length, mTextRect)
            width = paddingLeft + paddingRight + mTextRect.width()
        } else {
            // 默认宽度
            width = 200
        }

        if (heightMode == MeasureSpec.EXACTLY) {
            height = heightSize
        } else if (!verificationText.isNullOrEmpty()) {
            mPaint.getTextBounds(verificationText, 0, verificationText!!.length, mTextRect)
            height = paddingBottom + paddingTop + mTextRect.height()
        } else {
            // 默认高度
            height = 100
        }

        setMeasuredDimension(width, height)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        
        // 画背景色
        canvas.drawColor(verificationCodeBackground)

        // 绘制文本
        if (!verificationText.isNullOrEmpty()) {
            mPaint.style = Paint.Style.FILL_AND_STROKE
            // 设置文本是否加粗
            if (isTextBold) {
                mPaint.typeface = Typeface.DEFAULT_BOLD
            }
            mPaint.color = textColor
            // 设置文本的下划线
            mPaint.isUnderlineText = isUnderLine
            // 设置文本倾斜度
            mPaint.textSkewX = textSkewX
            canvas.drawText(
                verificationText!!,
                width / 2f - mTextRect.width() / 2f - mTextRect.left,
                height / 2f + mTextRect.height() / 2f,
                mPaint
            )
        }

        // 绘制干扰圆点
        if (isShowInterferenceCircles) {
            mPaint.style = Paint.Style.FILL
            if (interferenceCirclesCount > 0) {
                // 根据控件的长宽，随机获得一个点的坐标进行绘制圆点
                for (i in 0 until interferenceCirclesCount) {
                    // 干扰圆点的颜色
                    mPaint.color = if (isCircleColorRandom) {
                        Color.parseColor(getRandomColor())
                    } else {
                        mInterferenceCirclesColor
                    }
                    val pointX = mRandom.nextFloat() * width
                    val pointY = mRandom.nextFloat() * height
                    canvas.drawCircle(pointX, pointY, interferenceCirclesRadius, mPaint)
                }
            } else {
                throw IllegalArgumentException("干扰圆点的数量必须大于0！")
            }
        }

        // 绘制干扰线条
        if (isShowInterferenceLines) {
            mPaint.style = Paint.Style.STROKE
            // 干扰线条的宽度
            mPaint.strokeWidth = interferenceLinesWidth
            if (interferenceLinesCount > 0) {
                // 画干扰线条
                for (i in 0 until interferenceLinesCount) {
                    // 干扰线条的颜色
                    mPaint.color = if (isLineColorRandom) {
                        Color.parseColor(getRandomColor())
                    } else {
                        mInterferenceLinesColor
                    }
                    val startX = mRandom.nextFloat() * width
                    val startY = mRandom.nextFloat() * height
                    val stopX = mRandom.nextFloat() * width
                    val stopY = mRandom.nextFloat() * height
                    canvas.drawLine(startX, startY, stopX, stopY, mPaint)
                }
            } else {
                throw IllegalArgumentException("干扰线条的数量必须大于0！")
            }
        }
    }

    /**
     * 随机生成一个16进制的颜色值
     * @return 生成的16进制的颜色值
     */
    private fun getRandomColor(): String {
        var r = Integer.toHexString(mRandom.nextInt(256)).uppercase()
        var g = Integer.toHexString(mRandom.nextInt(256)).uppercase()
        var b = Integer.toHexString(mRandom.nextInt(256)).uppercase()

        r = if (r.length == 1) "0$r" else r
        g = if (g.length == 1) "0$g" else g
        b = if (b.length == 1) "0$b" else b

        return "#$r$g$b"
    }
}
