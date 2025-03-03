package edu.sjsu.android.project2zaybasyed;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class MyView extends View {
    private final int BALL_SIZE = 150;
    private Bitmap field, ball;
    private float originX;
    private float originY;
    private float horizontalBound;
    private float verticalBound;
    private Particle particle;
    private MyListener listener;
    private Paint paint;
    private int viewWidth, viewHeight;

    public MyView(Context context) {
        super(context);
        listener = new MyListener(context);
        particle = new Particle();
        field = BitmapFactory.decodeResource(getResources(), R.drawable.field);
        ball = BitmapFactory.decodeResource(getResources(), R.drawable.ball);
        ball = Bitmap.createScaledBitmap(ball, BALL_SIZE, BALL_SIZE, true);
        paint = new Paint();
    }

    public MyListener getListener() {
        return listener;
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        viewWidth = w;
        viewHeight = h;
        field = Bitmap.createScaledBitmap(field, w, h, false);
        originX = w / 2f;
        originY = h / 2f;
        horizontalBound = (w - BALL_SIZE) / 2f;
        verticalBound = (h - BALL_SIZE) / 2f;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(field, 0, 0, paint);
        float ballX = originX - BALL_SIZE / 2f + particle.mPosX;
        float ballY = originY - BALL_SIZE / 2f - particle.mPosY;
        ballX = Math.max(0, Math.min(ballX, getWidth() - BALL_SIZE));
        ballY = Math.max(0, Math.min(ballY, getHeight() - BALL_SIZE));
        canvas.drawBitmap(ball, ballX, ballY, paint);
        particle.updatePosition(listener.getX(), listener.getY(), listener.getTimestamp());
        particle.resolveCollisionWithBounds(horizontalBound, verticalBound);
        paint.setColor(Color.BLACK);
        paint.setTextSize(100);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("Zayba Syed", originX,originY+verticalBound-50,paint);
        invalidate();
    }
}