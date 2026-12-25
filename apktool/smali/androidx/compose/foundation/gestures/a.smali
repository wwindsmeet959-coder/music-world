.class public abstract Landroidx/compose/foundation/gestures/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lr/a0;

.field public static final b:Lr/Z;

.field public static final c:Lr/b0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lr/a0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/compose/foundation/gestures/a;->a:Lr/a0;

    new-instance v0, Lr/Z;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/compose/foundation/gestures/a;->b:Lr/Z;

    new-instance v0, Lr/b0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/compose/foundation/gestures/a;->c:Lr/b0;

    return-void
.end method

.method public static final a(Lr/w0;JLw2/c;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p3, Lr/c0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lr/c0;

    iget v1, v0, Lr/c0;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr/c0;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr/c0;

    invoke-direct {v0, p3}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p3, v0, Lr/c0;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/c0;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lr/c0;->e:LE2/t;

    iget-object p1, v0, Lr/c0;->d:Lr/w0;

    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p3, p0

    move-object p0, p1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p3, LE2/t;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    sget-object v2, Lp/j0;->d:Lp/j0;

    new-instance v10, Lr/d0;

    const/4 v9, 0x0

    move-object v4, v10

    move-object v5, p0

    move-wide v6, p1

    move-object v8, p3

    invoke-direct/range {v4 .. v9}, Lr/d0;-><init>(Lr/w0;JLE2/t;Lu2/d;)V

    iput-object p0, v0, Lr/c0;->d:Lr/w0;

    iput-object p3, v0, Lr/c0;->e:LE2/t;

    iput v3, v0, Lr/c0;->g:I

    invoke-virtual {p0, v2, v10, v0}, Lr/w0;->e(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    iget p1, p3, LE2/t;->d:F

    invoke-virtual {p0, p1}, Lr/w0;->g(F)J

    move-result-wide p0

    new-instance v1, Lb0/c;

    invoke-direct {v1, p0, p1}, Lb0/c;-><init>(J)V

    :goto_2
    return-object v1
.end method

.method public static final b(LV/q;Lr/o0;Lr/T;Lp/q0;ZZLr/m;Ls/i;Lr/d;)LV/q;
    .locals 10

    new-instance v9, Landroidx/compose/foundation/gestures/ScrollableElement;

    move-object v0, v9

    move-object v1, p3

    move-object/from16 v2, p8

    move-object/from16 v3, p6

    move-object v4, p2

    move-object v5, p1

    move-object/from16 v6, p7

    move v7, p4

    move v8, p5

    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/gestures/ScrollableElement;-><init>(Lp/q0;Lr/d;Lr/m;Lr/T;Lr/o0;Ls/i;ZZ)V

    move-object v0, p0

    invoke-interface {p0, v9}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    return-object v0
.end method
