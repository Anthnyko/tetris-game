package util;

import edu.uw.tcss.model.GameControls.GameState;
import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Utility class for painting special visual effects for the Tetris board.
 *
 * @author Claude.Ai, Chris Chun.
 * @version v1.0
 */
public final class BoardBackgroundEffects {

    /**
     * Color for Panic State.
     */
    private static final Color PANIC_COLOR = new Color(255, 0, 0, 180);

    /**
     * Color for Worry State.
     */
    private static final Color WORRY_COLOR =  new Color(255, 255, 0, 180);

    /** Animation period in nanoseconds for a full pulse cycle (e.g., 2 seconds). */
    private static final double ANIMATION_PERIOD_NS = 2_000_000_000.0;

    /** Maximum inset depth for the border effect. */
    private static final int MAX_INSET_DEPTH = 50;

    /** Minimum inset depth for the border effect. */
    private static final int MIN_INSET_DEPTH = 20;

    // --- Constants for Easing Function ---
    /** The pivot point for the ease-in-out function. */
    private static final double EASE_PIVOT = 0.5;

    /** Coefficient used for the ease-in portion (4 * t^3). */
    private static final double EASE_IN_CUBIC_COEFFICIENT = 4.0;

    /** The power to raise the time to (cubic) for the ease-in portion. */
    private static final double EASE_CUBIC_POWER = 3.0;

    /** Coefficient and divisor used for the ease-out portion (1 - ((-2t+2)^3 / 2)). */
    private static final double EASE_OUT_COEFFICIENT = -2.0;

    /** Constant term used for the ease-out portion. */
    private static final double EASE_OUT_CONSTANT = 2.0;

    /** Divisor for the ease-out portion. */
    private static final double EASE_OUT_DIVISOR = 2.0;

    private BoardBackgroundEffects() {
        super();
        // Utility class - prevent instantiation
    }


    // ---------------------------------------------

    /**
     * Paints an animated, pulsating inset border effect for WORRY or PANIC game states.
     * The effect creates a CSS box-shadow-like appearance that pulses inward from the edges.
     *
     * @param theState the current game state (WORRY = yellow, PANIC = red)
     * @param theWidth the width of the component
     * @param theHeight the height of the component
     * @param theGraphics the Graphics2D object to paint with
     */
    public static void paintPanicOrWorryBackground(final GameState theState,
                                                   final int theWidth,
                                                   final int theHeight,
                                                   final Graphics2D theGraphics) {
        // Determine color based on game state
        final Color effectColor = theState == GameState.PANIC ? PANIC_COLOR : WORRY_COLOR;

        // Calculate pulsating inset depth with smooth easing based on time
        final long currentTime = System.nanoTime();
        // Uses ANIMATION_PERIOD_NS instead of the deprecated ANIMATION_SPEED constant
        final double rawPulse = Math.sin(currentTime * 2 * Math.PI / ANIMATION_PERIOD_NS);

        // Normalized pulse: 0 to 1
        final double normalizedPulse = (rawPulse + 1) / 2;

        // Apply easing function for smoother animation (ease-in-out)
        final double easedPulse = easeInOutCubic(normalizedPulse);

        final int insetDepth = MIN_INSET_DEPTH
                +  (int) (easedPulse * (MAX_INSET_DEPTH - MIN_INSET_DEPTH));

        // Save original composite for restoration
        final var originalComposite = theGraphics.getComposite();

        // Paint inset shadow on all four sides and corners
        paintInsetShadow(theGraphics, theWidth, theHeight, insetDepth, effectColor);

        // Restore original composite
        theGraphics.setComposite(originalComposite);
    }
    /**
     * Easing function for smooth animation transitions (ease-in-out cubic).
     *
     * @param theTime normalized time value between 0 and 1
     * @return eased value between 0 and 1
     */
    private static double easeInOutCubic(final double theTime) {
        return theTime < EASE_PIVOT
                ? EASE_IN_CUBIC_COEFFICIENT * theTime * theTime * theTime
                : 1 - Math.pow(EASE_OUT_COEFFICIENT * theTime + EASE_OUT_CONSTANT,
                EASE_CUBIC_POWER) / EASE_OUT_DIVISOR;
    }

    /**
     * Paints the inset shadow effect on all four sides of the component.
     *
     * @param theGraphics the Graphics2D object
     * @param theWidth component width
     * @param theHeight component height
     * @param theDepth how deep the shadow extends inward
     * @param theColor the color of the shadow effect
     */
    private static void paintInsetShadow(final Graphics2D theGraphics,
                                         final int theWidth,
                                         final int theHeight,
                                         final int theDepth,
                                         final Color theColor) {
        // Prepare colors for gradients
        final Color transparent = new Color(theColor.getRed(), theColor.getGreen(),
                theColor.getBlue(), 0);
        // Use a slightly more subtle mid-color
        final Color midColor = new Color(theColor.getRed(), theColor.getGreen(),
                theColor.getBlue(), 100);

        // Instantiate the EffectParams record
        final EffectParams params = new EffectParams(theGraphics, theWidth, theHeight,
                theDepth, theColor, midColor, transparent);

        // --- 1. Paint Side Edges (Middle Sections) ---
        paintTopInsetGradient(params);
        paintBottomInsetGradient(params);
        paintLeftInsetGradient(params);
        paintRightInsetGradient(params);

        // --- 2. Paint Corner Gradients ---
        // Top-left corner (Diagonal gradient from 0,0)
        paintCornerInsetGradient(0, 0, params);

        // Top-right corner (Diagonal gradient from width, 0)
        paintCornerInsetGradient(params.myWidth(), 0, params);

        // Bottom-left corner (Diagonal gradient from 0, height)
        paintCornerInsetGradient(0, params.myHeight(), params);

        // Bottom-right corner (Diagonal gradient from width, height)
        paintCornerInsetGradient(params.myWidth(), params.myHeight(), params);
    }

    /**
     * Paints a diagonal linear gradient for a corner inset effect.
     *
     * @param theX The corner's x-coordinate (0 or theWidth)
     * @param theY The corner's y-coordinate (0 or theHeight)
     * @param theParams The aggregated parameters record.
     */
    private static void paintCornerInsetGradient(final int theX,
                                                 final int theY,
                                                 final EffectParams theParams) {

        final float[] fractions = {0.0f, 0.6f, 1.0f};
        final Color[] colors = {
                theParams.myColor(),
                theParams.myMidColor(),
                theParams.myTransparent()
        };

        final int depth = theParams.myDepth();
        final Graphics2D graphics = theParams.myGraphics();

        // Determine the end point of the gradient based on the corner
        final int endX = theX == 0 ? depth : theX - depth;
        final int endY = theY == 0 ? depth : theY - depth;

        final var gradient = new java.awt.LinearGradientPaint(
                theX, theY, endX, endY, fractions, colors
        );

        graphics.setPaint(gradient);

        // Draw a rectangle large enough to cover the corner and blend into sides
        final int size = depth * 2;
        final int drawX = theX == 0 ? theX : theX - size;
        final int drawY = theY == 0 ? theY : theY - size;

        graphics.fillRect(drawX, drawY, size, size);
    }

    private static void paintTopInsetGradient(final EffectParams theParams) {
        final float[] fractions = {0.0f, 0.6f, 1.0f};
        final Color[] colors = {
                theParams.myColor(),
                theParams.myMidColor(),
                theParams.myTransparent()
        };
        final var gradient = new java.awt.LinearGradientPaint(
                0, 0, 0, theParams.myDepth(), fractions, colors
        );
        theParams.myGraphics().setPaint(gradient);
        theParams.myGraphics().fillRect(0, 0, theParams.myWidth(), theParams.myDepth());
    }

    private static void paintBottomInsetGradient(final EffectParams theParams) {
        final float[] fractions = {0.0f, 0.6f, 1.0f};
        final Color[] colors = {
                theParams.myColor(),
                theParams.myMidColor(),
                theParams.myTransparent()
        };
        final var gradient = new java.awt.LinearGradientPaint(
                0, theParams.myHeight(), 0,
                theParams.myHeight() - theParams.myDepth(), fractions, colors
        );
        theParams.myGraphics().setPaint(gradient);
        theParams.myGraphics().fillRect(0, theParams.myHeight() - theParams.myDepth(),
                theParams.myWidth(), theParams.myDepth());
    }

    private static void paintLeftInsetGradient(final EffectParams theParams) {
        final float[] fractions = {0.0f, 0.6f, 1.0f};
        final Color[] colors = {
                theParams.myColor(),
                theParams.myMidColor(),
                theParams.myTransparent()
        };
        final var gradient = new java.awt.LinearGradientPaint(
                0, 0, theParams.myDepth(), 0, fractions, colors
        );
        theParams.myGraphics().setPaint(gradient);
        theParams.myGraphics().fillRect(0, 0, theParams.myDepth(), theParams.myHeight());
    }

    private static void paintRightInsetGradient(final EffectParams theParams) {
        final float[] fractions = {0.0f, 0.6f, 1.0f};
        final Color[] colors = {
                theParams.myColor(),
                theParams.myMidColor(),
                theParams.myTransparent()};
        final var gradient = new java.awt.LinearGradientPaint(
                theParams.myWidth(),
                0,
                theParams.myWidth() - theParams.myDepth(),
                0,
                fractions,
                colors
        );
        theParams.myGraphics().setPaint(gradient);
        theParams.myGraphics().fillRect(theParams.myWidth() - theParams.myDepth(), 0,
                theParams.myDepth(), theParams.myHeight());
    }

    // --- Record for Parameter Object Pattern ---

    /**
     * Record to aggregate common parameters for gradient painting.
     * This replaces the lengthy constructor/fields/getters of a standard class.
     *
     * @param myGraphics    The Graphics2D object to draw with.
     * @param myWidth       The current width of the component.
     * @param myHeight      The current height of the component.
     * @param myDepth       The current depth of the inset effect.
     * @param myColor       The solid effect color.
     * @param myMidColor    The mid-range, semi-transparent color.
     * @param myTransparent The fully transparent color.
     */
    private record EffectParams(Graphics2D myGraphics, int myWidth, int myHeight, int myDepth,
                                Color myColor, Color myMidColor, Color myTransparent) {
        // The compact constructor can be omitted entirely as no validation is needed.
    }
}