.class public final LA/x;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LA/x;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LA/x;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LA/x;->a:LA/x;

    return-void
.end method

.method private final C(LA/M;Landroid/view/inputmethod/SelectGesture;LA/L;)V
    .locals 0

    invoke-static {p2}, LA/n;->e(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    invoke-static {p2}, LA/n;->b(Landroid/view/inputmethod/SelectGesture;)I

    move-result p1

    invoke-direct {p0, p1}, LA/x;->G(I)I

    const/4 p1, 0x0

    throw p1
.end method

.method private final D(Ly/b0;Landroid/view/inputmethod/SelectGesture;LC/X;)V
    .locals 3

    if-eqz p3, :cond_2

    invoke-static {p2}, LA/n;->e(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    move-result-object v0

    invoke-static {v0}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v0

    invoke-static {p2}, LA/n;->b(Landroid/view/inputmethod/SelectGesture;)I

    move-result p2

    invoke-direct {p0, p2}, LA/x;->G(I)I

    move-result p2

    invoke-static {p1, v0, p2}, LE1/b;->Q(Ly/b0;Lb0/d;I)J

    move-result-wide p1

    iget-object v0, p3, LC/X;->d:Ly/b0;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1, p2}, Ly/b0;->f(J)V

    :goto_0
    iget-object v0, p3, LC/X;->d:Ly/b0;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    sget-wide v1, LD0/I;->b:J

    invoke-virtual {v0, v1, v2}, Ly/b0;->e(J)V

    :goto_1
    invoke-static {p1, p2}, LD0/I;->b(J)Z

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, 0x0

    invoke-virtual {p3, p1}, LC/X;->p(Z)V

    sget-object p1, Ly/P;->d:Ly/P;

    invoke-virtual {p3, p1}, LC/X;->n(Ly/P;)V

    :cond_2
    return-void
.end method

.method private final E(LA/M;Landroid/view/inputmethod/SelectRangeGesture;LA/L;)V
    .locals 0

    invoke-static {p2}, LA/n;->f(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    invoke-static {p2}, LA/n;->s(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    invoke-static {p2}, LA/t;->c(Landroid/view/inputmethod/SelectRangeGesture;)I

    move-result p1

    invoke-direct {p0, p1}, LA/x;->G(I)I

    const/4 p1, 0x0

    throw p1
.end method

.method private final F(Ly/b0;Landroid/view/inputmethod/SelectRangeGesture;LC/X;)V
    .locals 3

    if-eqz p3, :cond_2

    invoke-static {p2}, LA/n;->f(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object v0

    invoke-static {v0}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v0

    invoke-static {p2}, LA/n;->s(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object v1

    invoke-static {v1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v1

    invoke-static {p2}, LA/t;->c(Landroid/view/inputmethod/SelectRangeGesture;)I

    move-result p2

    invoke-direct {p0, p2}, LA/x;->G(I)I

    move-result p2

    invoke-static {p1, v0, v1, p2}, LE1/b;->o(Ly/b0;Lb0/d;Lb0/d;I)J

    move-result-wide p1

    iget-object v0, p3, LC/X;->d:Ly/b0;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1, p2}, Ly/b0;->f(J)V

    :goto_0
    iget-object v0, p3, LC/X;->d:Ly/b0;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    sget-wide v1, LD0/I;->b:J

    invoke-virtual {v0, v1, v2}, Ly/b0;->e(J)V

    :goto_1
    invoke-static {p1, p2}, LD0/I;->b(J)Z

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, 0x0

    invoke-virtual {p3, p1}, LC/X;->p(Z)V

    sget-object p1, Ly/P;->d:Ly/P;

    invoke-virtual {p3, p1}, LC/X;->n(Ly/P;)V

    :cond_2
    return-void
.end method

.method private final G(I)I
    .locals 1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    const/4 v0, 0x0

    :cond_0
    return v0
.end method

.method private final a(LA/M;Landroid/view/inputmethod/HandwritingGesture;)I
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method private final b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/inputmethod/HandwritingGesture;",
            "LD2/c;",
            ")I"
        }
    .end annotation

    invoke-static {p1}, LA/t;->q(Landroid/view/inputmethod/HandwritingGesture;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x3

    return p1

    :cond_0
    new-instance v0, LJ0/a;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LJ0/a;-><init>(Ljava/lang/String;I)V

    invoke-interface {p2, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x5

    return p1
.end method

.method private final c(LA/M;Landroid/view/inputmethod/DeleteGesture;LA/L;)I
    .locals 0

    invoke-static {p2}, LA/n;->a(Landroid/view/inputmethod/DeleteGesture;)I

    move-result p1

    invoke-direct {p0, p1}, LA/x;->G(I)I

    invoke-static {p2}, LA/n;->d(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    const/4 p1, 0x0

    throw p1
.end method

.method private final d(Ly/b0;Landroid/view/inputmethod/DeleteGesture;LD0/g;LD2/c;)I
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/b0;",
            "Landroid/view/inputmethod/DeleteGesture;",
            "LD0/g;",
            "LD2/c;",
            ")I"
        }
    .end annotation

    invoke-static {p2}, LA/n;->a(Landroid/view/inputmethod/DeleteGesture;)I

    move-result v0

    invoke-direct {p0, v0}, LA/x;->G(I)I

    move-result v0

    invoke-static {p2}, LA/n;->d(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    move-result-object v1

    invoke-static {v1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v1

    invoke-static {p1, v1, v0}, LE1/b;->Q(Ly/b0;Lb0/d;I)J

    move-result-wide v3

    invoke-static {v3, v4}, LD0/I;->b(J)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, LA/x;->a:LA/x;

    invoke-static {p2}, LA/t;->n(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object p2

    invoke-direct {p1, p2, p4}, LA/x;->b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    if-ne v0, p1, :cond_1

    move v6, p1

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    move v6, p2

    :goto_0
    move-object v2, p0

    move-object v5, p3

    move-object v7, p4

    invoke-direct/range {v2 .. v7}, LA/x;->h(JLD0/g;ZLD2/c;)V

    return p1
.end method

.method private final e(LA/M;Landroid/view/inputmethod/DeleteRangeGesture;LA/L;)I
    .locals 0

    invoke-static {p2}, LA/t;->b(Landroid/view/inputmethod/DeleteRangeGesture;)I

    move-result p1

    invoke-direct {p0, p1}, LA/x;->G(I)I

    invoke-static {p2}, LA/t;->f(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    invoke-static {p2}, LA/t;->A(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    const/4 p1, 0x0

    throw p1
.end method

.method private final f(Ly/b0;Landroid/view/inputmethod/DeleteRangeGesture;LD0/g;LD2/c;)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/b0;",
            "Landroid/view/inputmethod/DeleteRangeGesture;",
            "LD0/g;",
            "LD2/c;",
            ")I"
        }
    .end annotation

    invoke-static {p2}, LA/t;->b(Landroid/view/inputmethod/DeleteRangeGesture;)I

    move-result v0

    invoke-direct {p0, v0}, LA/x;->G(I)I

    move-result v0

    invoke-static {p2}, LA/t;->f(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object v1

    invoke-static {v1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v1

    invoke-static {p2}, LA/t;->A(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object v2

    invoke-static {v2}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v2

    invoke-static {p1, v1, v2, v0}, LE1/b;->o(Ly/b0;Lb0/d;Lb0/d;I)J

    move-result-wide v4

    invoke-static {v4, v5}, LD0/I;->b(J)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, LA/x;->a:LA/x;

    invoke-static {p2}, LA/t;->n(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object p2

    invoke-direct {p1, p2, p4}, LA/x;->b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    if-ne v0, p1, :cond_1

    move v7, p1

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    move v7, p2

    :goto_0
    move-object v3, p0

    move-object v6, p3

    move-object v8, p4

    invoke-direct/range {v3 .. v8}, LA/x;->h(JLD0/g;ZLD2/c;)V

    return p1
.end method

.method private final g(LA/M;JZ)V
    .locals 0

    const/4 p1, 0x0

    if-eqz p4, :cond_0

    throw p1

    :cond_0
    throw p1
.end method

.method private final h(JLD0/g;ZLD2/c;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LD0/g;",
            "Z",
            "LD2/c;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    const-wide v1, 0xffffffffL

    if-eqz p4, :cond_7

    sget p4, LD0/I;->c:I

    const/16 p4, 0x20

    shr-long v3, p1, p4

    long-to-int p4, v3

    and-long v3, p1, v1

    long-to-int v3, v3

    const/16 v4, 0xa

    if-lez p4, :cond_0

    invoke-static {p3, p4}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    move-result v5

    goto :goto_0

    :cond_0
    move v5, v4

    :goto_0
    iget-object v6, p3, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-ge v3, v6, :cond_1

    invoke-static {p3, v3}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v4

    :cond_1
    invoke-static {v5}, LE1/b;->W(I)Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-static {v4}, LE1/b;->V(I)Z

    move-result v6

    if-nez v6, :cond_2

    invoke-static {v4}, LE1/b;->U(I)Z

    move-result v6

    if-eqz v6, :cond_4

    :cond_2
    invoke-static {v5}, Ljava/lang/Character;->charCount(I)I

    move-result p1

    sub-int/2addr p4, p1

    if-eqz p4, :cond_3

    invoke-static {p3, p4}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    move-result v5

    invoke-static {v5}, LE1/b;->W(I)Z

    move-result p1

    if-nez p1, :cond_2

    :cond_3
    invoke-static {p4, v3}, Lm0/d;->p(II)J

    move-result-wide p1

    goto :goto_1

    :cond_4
    invoke-static {v4}, LE1/b;->W(I)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-static {v5}, LE1/b;->V(I)Z

    move-result v6

    if-nez v6, :cond_5

    invoke-static {v5}, LE1/b;->U(I)Z

    move-result v5

    if-eqz v5, :cond_7

    :cond_5
    invoke-static {v4}, Ljava/lang/Character;->charCount(I)I

    move-result p1

    add-int/2addr v3, p1

    iget-object p1, p3, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-eq v3, p1, :cond_6

    invoke-static {p3, v3}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v4

    invoke-static {v4}, LE1/b;->W(I)Z

    move-result p1

    if-nez p1, :cond_5

    :cond_6
    invoke-static {p4, v3}, Lm0/d;->p(II)J

    move-result-wide p1

    :cond_7
    :goto_1
    new-instance p3, LJ0/v;

    and-long/2addr v1, p1

    long-to-int p4, v1

    invoke-direct {p3, p4, p4}, LJ0/v;-><init>(II)V

    invoke-static {p1, p2}, LD0/I;->c(J)I

    move-result p1

    new-instance p2, LJ0/g;

    invoke-direct {p2, p1, v0}, LJ0/g;-><init>(II)V

    const/4 p1, 0x2

    new-array p1, p1, [LJ0/i;

    aput-object p3, p1, v0

    const/4 p3, 0x1

    aput-object p2, p1, p3

    new-instance p2, LA/y;

    invoke-direct {p2, p1}, LA/y;-><init>([LJ0/i;)V

    invoke-interface {p5, p2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private final k(LA/M;Landroid/view/inputmethod/InsertGesture;LA/L;Lv0/N0;)I
    .locals 0

    invoke-static {p2}, LA/n;->c(Landroid/view/inputmethod/InsertGesture;)Landroid/graphics/PointF;

    move-result-object p1

    iget p2, p1, Landroid/graphics/PointF;->x:F

    iget p1, p1, Landroid/graphics/PointF;->y:F

    invoke-static {p2, p1}, La/a;->P(FF)J

    const/4 p1, 0x0

    throw p1
.end method

.method private final l(Ly/b0;Landroid/view/inputmethod/InsertGesture;Lv0/N0;LD2/c;)I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/b0;",
            "Landroid/view/inputmethod/InsertGesture;",
            "Lv0/N0;",
            "LD2/c;",
            ")I"
        }
    .end annotation

    if-nez p3, :cond_0

    invoke-static {p2}, LA/t;->n(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object p1

    invoke-direct {p0, p1, p4}, LA/x;->b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I

    move-result p1

    return p1

    :cond_0
    invoke-static {p2}, LA/n;->c(Landroid/view/inputmethod/InsertGesture;)Landroid/graphics/PointF;

    move-result-object v0

    iget v1, v0, Landroid/graphics/PointF;->x:F

    iget v0, v0, Landroid/graphics/PointF;->y:F

    invoke-static {v1, v0}, La/a;->P(FF)J

    move-result-wide v0

    invoke-virtual {p1}, Ly/b0;->d()Ly/D0;

    move-result-object v2

    const/4 v3, 0x1

    const/4 v4, -0x1

    if-eqz v2, :cond_2

    iget-object v2, v2, Ly/D0;->a:LD0/G;

    iget-object v2, v2, LD0/G;->b:LD0/n;

    invoke-virtual {p1}, Ly/b0;->c()Ls0/r;

    move-result-object v5

    if-eqz v5, :cond_2

    invoke-interface {v5, v0, v1}, Ls0/r;->M(J)J

    move-result-wide v0

    invoke-static {v2, v0, v1, p3}, LE1/b;->M(LD0/n;JLv0/N0;)I

    move-result p3

    if-ne p3, v4, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v2, p3}, LD0/n;->d(I)F

    move-result v5

    invoke-virtual {v2, p3}, LD0/n;->b(I)F

    move-result p3

    add-float/2addr p3, v5

    const/high16 v5, 0x40000000    # 2.0f

    div-float/2addr p3, v5

    invoke-static {v3, v0, v1, p3}, Lb0/c;->a(IJF)J

    move-result-wide v0

    invoke-virtual {v2, v0, v1}, LD0/n;->e(J)I

    move-result p3

    goto :goto_1

    :cond_2
    :goto_0
    move p3, v4

    :goto_1
    if-eq p3, v4, :cond_4

    invoke-virtual {p1}, Ly/b0;->d()Ly/D0;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object p1, p1, Ly/D0;->a:LD0/G;

    invoke-static {p1, p3}, LE1/b;->p(LD0/G;I)Z

    move-result p1

    if-ne p1, v3, :cond_3

    goto :goto_2

    :cond_3
    invoke-static {p2}, LA/n;->n(Landroid/view/inputmethod/InsertGesture;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p3, p1, p4}, LA/x;->m(ILjava/lang/String;LD2/c;)V

    return v3

    :cond_4
    :goto_2
    invoke-static {p2}, LA/t;->n(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object p1

    invoke-direct {p0, p1, p4}, LA/x;->b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I

    move-result p1

    return p1
.end method

.method private final m(ILjava/lang/String;LD2/c;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "LD2/c;",
            ")V"
        }
    .end annotation

    new-instance v0, LJ0/v;

    invoke-direct {v0, p1, p1}, LJ0/v;-><init>(II)V

    new-instance p1, LJ0/a;

    const/4 v1, 0x1

    invoke-direct {p1, p2, v1}, LJ0/a;-><init>(Ljava/lang/String;I)V

    const/4 p2, 0x2

    new-array p2, p2, [LJ0/i;

    const/4 v2, 0x0

    aput-object v0, p2, v2

    aput-object p1, p2, v1

    new-instance p1, LA/y;

    invoke-direct {p1, p2}, LA/y;-><init>([LJ0/i;)V

    invoke-interface {p3, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private final n(LA/M;Landroid/view/inputmethod/JoinOrSplitGesture;LA/L;Lv0/N0;)I
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method private final o(Ly/b0;Landroid/view/inputmethod/JoinOrSplitGesture;LD0/g;Lv0/N0;LD2/c;)I
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/b0;",
            "Landroid/view/inputmethod/JoinOrSplitGesture;",
            "LD0/g;",
            "Lv0/N0;",
            "LD2/c;",
            ")I"
        }
    .end annotation

    if-nez p4, :cond_0

    invoke-static {p2}, LA/t;->n(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object p1

    invoke-direct {p0, p1, p5}, LA/x;->b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I

    move-result p1

    return p1

    :cond_0
    invoke-static {p2}, LA/t;->d(Landroid/view/inputmethod/JoinOrSplitGesture;)Landroid/graphics/PointF;

    move-result-object v0

    iget v1, v0, Landroid/graphics/PointF;->x:F

    iget v0, v0, Landroid/graphics/PointF;->y:F

    invoke-static {v1, v0}, La/a;->P(FF)J

    move-result-wide v0

    invoke-virtual {p1}, Ly/b0;->d()Ly/D0;

    move-result-object v2

    const/4 v3, 0x1

    const/4 v4, -0x1

    if-eqz v2, :cond_2

    iget-object v2, v2, Ly/D0;->a:LD0/G;

    iget-object v2, v2, LD0/G;->b:LD0/n;

    invoke-virtual {p1}, Ly/b0;->c()Ls0/r;

    move-result-object v5

    if-eqz v5, :cond_2

    invoke-interface {v5, v0, v1}, Ls0/r;->M(J)J

    move-result-wide v0

    invoke-static {v2, v0, v1, p4}, LE1/b;->M(LD0/n;JLv0/N0;)I

    move-result p4

    if-ne p4, v4, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v2, p4}, LD0/n;->d(I)F

    move-result v5

    invoke-virtual {v2, p4}, LD0/n;->b(I)F

    move-result p4

    add-float/2addr p4, v5

    const/high16 v5, 0x40000000    # 2.0f

    div-float/2addr p4, v5

    invoke-static {v3, v0, v1, p4}, Lb0/c;->a(IJF)J

    move-result-wide v0

    invoke-virtual {v2, v0, v1}, LD0/n;->e(J)I

    move-result p4

    goto :goto_1

    :cond_2
    :goto_0
    move p4, v4

    :goto_1
    if-eq p4, v4, :cond_9

    invoke-virtual {p1}, Ly/b0;->d()Ly/D0;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object p1, p1, Ly/D0;->a:LD0/G;

    invoke-static {p1, p4}, LE1/b;->p(LD0/G;I)Z

    move-result p1

    if-ne p1, v3, :cond_3

    goto :goto_6

    :cond_3
    move p1, p4

    :goto_2
    if-lez p1, :cond_5

    invoke-static {p3, p1}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    move-result p2

    invoke-static {p2}, LE1/b;->V(I)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    invoke-static {p2}, Ljava/lang/Character;->charCount(I)I

    move-result p2

    sub-int/2addr p1, p2

    goto :goto_2

    :cond_5
    :goto_3
    iget-object p2, p3, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p2

    if-ge p4, p2, :cond_7

    invoke-static {p3, p4}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result p2

    invoke-static {p2}, LE1/b;->V(I)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_4

    :cond_6
    invoke-static {p2}, Ljava/lang/Character;->charCount(I)I

    move-result p2

    add-int/2addr p4, p2

    goto :goto_3

    :cond_7
    :goto_4
    invoke-static {p1, p4}, Lm0/d;->p(II)J

    move-result-wide v5

    invoke-static {v5, v6}, LD0/I;->b(J)Z

    move-result p1

    if-eqz p1, :cond_8

    const/16 p1, 0x20

    shr-long p1, v5, p1

    long-to-int p1, p1

    const-string p2, " "

    invoke-direct {p0, p1, p2, p5}, LA/x;->m(ILjava/lang/String;LD2/c;)V

    goto :goto_5

    :cond_8
    const/4 v8, 0x0

    move-object v4, p0

    move-object v7, p3

    move-object v9, p5

    invoke-direct/range {v4 .. v9}, LA/x;->h(JLD0/g;ZLD2/c;)V

    :goto_5
    return v3

    :cond_9
    :goto_6
    invoke-static {p2}, LA/t;->n(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object p1

    invoke-direct {p0, p1, p5}, LA/x;->b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I

    move-result p1

    return p1
.end method

.method private final p(LA/M;Landroid/view/inputmethod/RemoveSpaceGesture;LA/L;Lv0/N0;)I
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method private final q(Ly/b0;Landroid/view/inputmethod/RemoveSpaceGesture;LD0/g;Lv0/N0;LD2/c;)I
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/b0;",
            "Landroid/view/inputmethod/RemoveSpaceGesture;",
            "LD0/g;",
            "Lv0/N0;",
            "LD2/c;",
            ")I"
        }
    .end annotation

    move-object/from16 v0, p4

    move-object/from16 v1, p5

    const/4 v2, 0x1

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-virtual/range {p1 .. p1}, Ly/b0;->d()Ly/D0;

    move-result-object v5

    const/4 v6, 0x0

    if-eqz v5, :cond_0

    iget-object v5, v5, Ly/D0;->a:LD0/G;

    goto :goto_0

    :cond_0
    move-object v5, v6

    :goto_0
    invoke-static/range {p2 .. p2}, LA/t;->e(Landroid/view/inputmethod/RemoveSpaceGesture;)Landroid/graphics/PointF;

    move-result-object v7

    iget v8, v7, Landroid/graphics/PointF;->x:F

    iget v7, v7, Landroid/graphics/PointF;->y:F

    invoke-static {v8, v7}, La/a;->P(FF)J

    move-result-wide v7

    invoke-static/range {p2 .. p2}, LA/t;->z(Landroid/view/inputmethod/RemoveSpaceGesture;)Landroid/graphics/PointF;

    move-result-object v9

    iget v10, v9, Landroid/graphics/PointF;->x:F

    iget v9, v9, Landroid/graphics/PointF;->y:F

    invoke-static {v10, v9}, La/a;->P(FF)J

    move-result-wide v9

    invoke-virtual/range {p1 .. p1}, Ly/b0;->c()Ls0/r;

    move-result-object v11

    const/4 v12, -0x1

    if-eqz v5, :cond_5

    if-nez v11, :cond_1

    goto :goto_2

    :cond_1
    invoke-interface {v11, v7, v8}, Ls0/r;->M(J)J

    move-result-wide v7

    invoke-interface {v11, v9, v10}, Ls0/r;->M(J)J

    move-result-wide v9

    iget-object v5, v5, LD0/G;->b:LD0/n;

    invoke-static {v5, v7, v8, v0}, LE1/b;->M(LD0/n;JLv0/N0;)I

    move-result v11

    invoke-static {v5, v9, v10, v0}, LE1/b;->M(LD0/n;JLv0/N0;)I

    move-result v0

    if-ne v11, v12, :cond_2

    if-ne v0, v12, :cond_4

    sget-wide v7, LD0/I;->b:J

    goto :goto_3

    :cond_2
    if-ne v0, v12, :cond_3

    goto :goto_1

    :cond_3
    invoke-static {v11, v0}, Ljava/lang/Math;->min(II)I

    move-result v11

    :goto_1
    move v0, v11

    :cond_4
    invoke-virtual {v5, v0}, LD0/n;->d(I)F

    move-result v11

    invoke-virtual {v5, v0}, LD0/n;->b(I)F

    move-result v0

    add-float/2addr v0, v11

    int-to-float v11, v3

    div-float/2addr v0, v11

    new-instance v11, Lb0/d;

    invoke-static {v7, v8}, Lb0/c;->d(J)F

    move-result v13

    invoke-static {v9, v10}, Lb0/c;->d(J)F

    move-result v14

    invoke-static {v13, v14}, Ljava/lang/Math;->min(FF)F

    move-result v13

    const v14, 0x3dcccccd    # 0.1f

    sub-float v15, v0, v14

    invoke-static {v7, v8}, Lb0/c;->d(J)F

    move-result v7

    invoke-static {v9, v10}, Lb0/c;->d(J)F

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Math;->max(FF)F

    move-result v7

    add-float/2addr v0, v14

    invoke-direct {v11, v13, v15, v7, v0}, Lb0/d;-><init>(FFFF)V

    sget-object v0, LD0/E;->a:LC/r;

    invoke-virtual {v5, v11, v4, v0}, LD0/n;->f(Lb0/d;ILC/r;)J

    move-result-wide v7

    goto :goto_3

    :cond_5
    :goto_2
    sget-wide v7, LD0/I;->b:J

    :goto_3
    invoke-static {v7, v8}, LD0/I;->b(J)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v0, LA/x;->a:LA/x;

    invoke-static/range {p2 .. p2}, LA/t;->n(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v2

    invoke-direct {v0, v2, v1}, LA/x;->b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I

    move-result v0

    return v0

    :cond_6
    new-instance v0, LE2/u;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput v12, v0, LE2/u;->d:I

    new-instance v5, LE2/u;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput v12, v5, LE2/u;->d:I

    invoke-static {v7, v8}, LD0/I;->e(J)I

    move-result v9

    invoke-static {v7, v8}, LD0/I;->d(J)I

    move-result v10

    move-object/from16 v11, p3

    invoke-virtual {v11, v9, v10}, LD0/g;->c(II)LD0/g;

    move-result-object v9

    const-string v10, "\\s+"

    invoke-static {v10}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v10

    const-string v11, "compile(...)"

    invoke-static {v11, v10}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v11, LA/w;

    invoke-direct {v11, v0, v5, v4}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v9, v9, LD0/g;->a:Ljava/lang/String;

    const-string v13, "input"

    invoke-static {v13, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v10, v9}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v10

    const-string v13, "matcher(...)"

    invoke-static {v13, v10}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v10, v4}, Ljava/util/regex/Matcher;->find(I)Z

    move-result v13

    if-nez v13, :cond_7

    goto :goto_4

    :cond_7
    new-instance v6, LN2/i;

    invoke-direct {v6, v10, v9}, LN2/i;-><init>(Ljava/util/regex/Matcher;Ljava/lang/String;)V

    :goto_4
    if-nez v6, :cond_8

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    goto :goto_5

    :cond_8
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13, v10}, Ljava/lang/StringBuilder;-><init>(I)V

    move v14, v4

    :cond_9
    invoke-virtual {v6}, LN2/i;->b()LK2/d;

    move-result-object v15

    iget v15, v15, LK2/b;->d:I

    invoke-virtual {v13, v9, v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v6}, LA/w;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v14, ""

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, LN2/i;->b()LK2/d;

    move-result-object v14

    iget v14, v14, LK2/b;->e:I

    add-int/2addr v14, v2

    invoke-virtual {v6}, LN2/i;->c()LN2/i;

    move-result-object v6

    if-ge v14, v10, :cond_a

    if-nez v6, :cond_9

    :cond_a
    if-ge v14, v10, :cond_b

    invoke-virtual {v13, v9, v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    :cond_b
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v9, "toString(...)"

    invoke-static {v9, v6}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :goto_5
    iget v0, v0, LE2/u;->d:I

    if-eq v0, v12, :cond_d

    iget v9, v5, LE2/u;->d:I

    if-ne v9, v12, :cond_c

    goto :goto_6

    :cond_c
    const/16 v10, 0x20

    shr-long v10, v7, v10

    long-to-int v10, v10

    add-int v11, v10, v0

    add-int/2addr v10, v9

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v9

    invoke-static {v7, v8}, LD0/I;->c(J)I

    move-result v7

    iget v5, v5, LE2/u;->d:I

    sub-int/2addr v7, v5

    sub-int/2addr v9, v7

    invoke-virtual {v6, v0, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const-string v5, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    invoke-static {v5, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v5, LJ0/v;

    invoke-direct {v5, v11, v10}, LJ0/v;-><init>(II)V

    new-instance v6, LJ0/a;

    invoke-direct {v6, v0, v2}, LJ0/a;-><init>(Ljava/lang/String;I)V

    new-array v0, v3, [LJ0/i;

    aput-object v5, v0, v4

    aput-object v6, v0, v2

    new-instance v3, LA/y;

    invoke-direct {v3, v0}, LA/y;-><init>([LJ0/i;)V

    invoke-interface {v1, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return v2

    :cond_d
    :goto_6
    invoke-static/range {p2 .. p2}, LA/t;->n(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object v0

    move-object/from16 v2, p0

    invoke-direct {v2, v0, v1}, LA/x;->b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I

    move-result v0

    return v0
.end method

.method private final r(LA/M;Landroid/view/inputmethod/SelectGesture;LA/L;)I
    .locals 0

    invoke-static {p2}, LA/n;->e(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    invoke-static {p2}, LA/n;->b(Landroid/view/inputmethod/SelectGesture;)I

    move-result p1

    invoke-direct {p0, p1}, LA/x;->G(I)I

    const/4 p1, 0x0

    throw p1
.end method

.method private final s(Ly/b0;Landroid/view/inputmethod/SelectGesture;LC/X;LD2/c;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/b0;",
            "Landroid/view/inputmethod/SelectGesture;",
            "LC/X;",
            "LD2/c;",
            ")I"
        }
    .end annotation

    invoke-static {p2}, LA/n;->e(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    move-result-object v0

    invoke-static {v0}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v0

    invoke-static {p2}, LA/n;->b(Landroid/view/inputmethod/SelectGesture;)I

    move-result v1

    invoke-direct {p0, v1}, LA/x;->G(I)I

    move-result v1

    invoke-static {p1, v0, v1}, LE1/b;->Q(Ly/b0;Lb0/d;I)J

    move-result-wide v0

    invoke-static {v0, v1}, LD0/I;->b(J)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, LA/x;->a:LA/x;

    invoke-static {p2}, LA/t;->n(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object p2

    invoke-direct {p1, p2, p4}, LA/x;->b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I

    move-result p1

    return p1

    :cond_0
    invoke-direct {p0, v0, v1, p3, p4}, LA/x;->v(JLC/X;LD2/c;)V

    const/4 p1, 0x1

    return p1
.end method

.method private final t(LA/M;Landroid/view/inputmethod/SelectRangeGesture;LA/L;)I
    .locals 0

    invoke-static {p2}, LA/n;->f(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    invoke-static {p2}, LA/n;->s(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    invoke-static {p2}, LA/t;->c(Landroid/view/inputmethod/SelectRangeGesture;)I

    move-result p1

    invoke-direct {p0, p1}, LA/x;->G(I)I

    const/4 p1, 0x0

    throw p1
.end method

.method private final u(Ly/b0;Landroid/view/inputmethod/SelectRangeGesture;LC/X;LD2/c;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/b0;",
            "Landroid/view/inputmethod/SelectRangeGesture;",
            "LC/X;",
            "LD2/c;",
            ")I"
        }
    .end annotation

    invoke-static {p2}, LA/n;->f(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object v0

    invoke-static {v0}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v0

    invoke-static {p2}, LA/n;->s(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    move-result-object v1

    invoke-static {v1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v1

    invoke-static {p2}, LA/t;->c(Landroid/view/inputmethod/SelectRangeGesture;)I

    move-result v2

    invoke-direct {p0, v2}, LA/x;->G(I)I

    move-result v2

    invoke-static {p1, v0, v1, v2}, LE1/b;->o(Ly/b0;Lb0/d;Lb0/d;I)J

    move-result-wide v0

    invoke-static {v0, v1}, LD0/I;->b(J)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, LA/x;->a:LA/x;

    invoke-static {p2}, LA/t;->n(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    move-result-object p2

    invoke-direct {p1, p2, p4}, LA/x;->b(Landroid/view/inputmethod/HandwritingGesture;LD2/c;)I

    move-result p1

    return p1

    :cond_0
    invoke-direct {p0, v0, v1, p3, p4}, LA/x;->v(JLC/X;LD2/c;)V

    const/4 p1, 0x1

    return p1
.end method

.method private final v(JLC/X;LD2/c;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LC/X;",
            "LD2/c;",
            ")V"
        }
    .end annotation

    new-instance v0, LJ0/v;

    sget v1, LD0/I;->c:I

    const/16 v1, 0x20

    shr-long v1, p1, v1

    long-to-int v1, v1

    const-wide v2, 0xffffffffL

    and-long/2addr p1, v2

    long-to-int p1, p1

    invoke-direct {v0, v1, p1}, LJ0/v;-><init>(II)V

    invoke-interface {p4, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p3, :cond_0

    const/4 p1, 0x1

    invoke-virtual {p3, p1}, LC/X;->f(Z)V

    :cond_0
    return-void
.end method

.method private final w(LA/M;Landroid/view/inputmethod/DeleteGesture;LA/L;)V
    .locals 0

    invoke-static {p2}, LA/n;->d(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    invoke-static {p2}, LA/n;->a(Landroid/view/inputmethod/DeleteGesture;)I

    move-result p1

    invoke-direct {p0, p1}, LA/x;->G(I)I

    const/4 p1, 0x0

    throw p1
.end method

.method private final x(Ly/b0;Landroid/view/inputmethod/DeleteGesture;LC/X;)V
    .locals 3

    if-eqz p3, :cond_2

    invoke-static {p2}, LA/n;->d(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    move-result-object v0

    invoke-static {v0}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v0

    invoke-static {p2}, LA/n;->a(Landroid/view/inputmethod/DeleteGesture;)I

    move-result p2

    invoke-direct {p0, p2}, LA/x;->G(I)I

    move-result p2

    invoke-static {p1, v0, p2}, LE1/b;->Q(Ly/b0;Lb0/d;I)J

    move-result-wide p1

    iget-object v0, p3, LC/X;->d:Ly/b0;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1, p2}, Ly/b0;->e(J)V

    :goto_0
    iget-object v0, p3, LC/X;->d:Ly/b0;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    sget-wide v1, LD0/I;->b:J

    invoke-virtual {v0, v1, v2}, Ly/b0;->f(J)V

    :goto_1
    invoke-static {p1, p2}, LD0/I;->b(J)Z

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, 0x0

    invoke-virtual {p3, p1}, LC/X;->p(Z)V

    sget-object p1, Ly/P;->d:Ly/P;

    invoke-virtual {p3, p1}, LC/X;->n(Ly/P;)V

    :cond_2
    return-void
.end method

.method private final y(LA/M;Landroid/view/inputmethod/DeleteRangeGesture;LA/L;)V
    .locals 0

    invoke-static {p2}, LA/t;->f(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    invoke-static {p2}, LA/t;->A(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object p1

    invoke-static {p1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    invoke-static {p2}, LA/t;->b(Landroid/view/inputmethod/DeleteRangeGesture;)I

    move-result p1

    invoke-direct {p0, p1}, LA/x;->G(I)I

    const/4 p1, 0x0

    throw p1
.end method

.method private final z(Ly/b0;Landroid/view/inputmethod/DeleteRangeGesture;LC/X;)V
    .locals 3

    if-eqz p3, :cond_2

    invoke-static {p2}, LA/t;->f(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object v0

    invoke-static {v0}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v0

    invoke-static {p2}, LA/t;->A(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    move-result-object v1

    invoke-static {v1}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v1

    invoke-static {p2}, LA/t;->b(Landroid/view/inputmethod/DeleteRangeGesture;)I

    move-result p2

    invoke-direct {p0, p2}, LA/x;->G(I)I

    move-result p2

    invoke-static {p1, v0, v1, p2}, LE1/b;->o(Ly/b0;Lb0/d;Lb0/d;I)J

    move-result-wide p1

    iget-object v0, p3, LC/X;->d:Ly/b0;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1, p2}, Ly/b0;->e(J)V

    :goto_0
    iget-object v0, p3, LC/X;->d:Ly/b0;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    sget-wide v1, LD0/I;->b:J

    invoke-virtual {v0, v1, v2}, Ly/b0;->f(J)V

    :goto_1
    invoke-static {p1, p2}, LD0/I;->b(J)Z

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, 0x0

    invoke-virtual {p3, p1}, LC/X;->p(Z)V

    sget-object p1, Ly/P;->d:Ly/P;

    invoke-virtual {p3, p1}, LC/X;->n(Ly/P;)V

    :cond_2
    return-void
.end method


# virtual methods
.method public final A(LA/M;Landroid/view/inputmethod/PreviewableHandwritingGesture;LA/L;Landroid/os/CancellationSignal;)Z
    .locals 1

    invoke-static {p2}, LA/t;->x(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p2}, LA/t;->o(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->C(LA/M;Landroid/view/inputmethod/SelectGesture;LA/L;)V

    goto :goto_0

    :cond_0
    invoke-static {p2}, LA/n;->r(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p2}, LA/n;->g(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->w(LA/M;Landroid/view/inputmethod/DeleteGesture;LA/L;)V

    goto :goto_0

    :cond_1
    invoke-static {p2}, LA/n;->u(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p2}, LA/n;->l(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->E(LA/M;Landroid/view/inputmethod/SelectRangeGesture;LA/L;)V

    goto :goto_0

    :cond_2
    invoke-static {p2}, LA/n;->w(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {p2}, LA/n;->h(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->y(LA/M;Landroid/view/inputmethod/DeleteRangeGesture;LA/L;)V

    :goto_0
    if-eqz p4, :cond_3

    new-instance p1, LA/v;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p4, p1}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    :cond_3
    const/4 p1, 0x1

    return p1

    :cond_4
    const/4 p1, 0x0

    return p1
.end method

.method public final B(Ly/b0;Landroid/view/inputmethod/PreviewableHandwritingGesture;LC/X;Landroid/os/CancellationSignal;)Z
    .locals 3

    iget-object v0, p1, Ly/b0;->j:LD0/g;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p1}, Ly/b0;->d()Ly/D0;

    move-result-object v2

    if-eqz v2, :cond_1

    iget-object v2, v2, Ly/D0;->a:LD0/G;

    iget-object v2, v2, LD0/G;->a:LD0/F;

    if-eqz v2, :cond_1

    iget-object v2, v2, LD0/F;->a:LD0/g;

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    invoke-virtual {v0, v2}, LD0/g;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v1

    :cond_2
    invoke-static {p2}, LA/t;->x(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p2}, LA/t;->o(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->D(Ly/b0;Landroid/view/inputmethod/SelectGesture;LC/X;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, LA/n;->r(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {p2}, LA/n;->g(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->x(Ly/b0;Landroid/view/inputmethod/DeleteGesture;LC/X;)V

    goto :goto_1

    :cond_4
    invoke-static {p2}, LA/n;->u(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {p2}, LA/n;->l(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->F(Ly/b0;Landroid/view/inputmethod/SelectRangeGesture;LC/X;)V

    goto :goto_1

    :cond_5
    invoke-static {p2}, LA/n;->w(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-static {p2}, LA/n;->h(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->z(Ly/b0;Landroid/view/inputmethod/DeleteRangeGesture;LC/X;)V

    :goto_1
    if-eqz p4, :cond_6

    new-instance p1, LA/u;

    const/4 p2, 0x0

    invoke-direct {p1, p2, p3}, LA/u;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p4, p1}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    :cond_6
    const/4 p1, 0x1

    return p1

    :cond_7
    return v1
.end method

.method public final i(LA/M;Landroid/view/inputmethod/HandwritingGesture;LA/L;Lv0/N0;)I
    .locals 1

    invoke-static {p2}, LA/t;->x(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p2}, LA/t;->o(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->r(LA/M;Landroid/view/inputmethod/SelectGesture;LA/L;)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-static {p2}, LA/n;->r(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p2}, LA/n;->g(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->c(LA/M;Landroid/view/inputmethod/DeleteGesture;LA/L;)I

    move-result p1

    goto :goto_0

    :cond_1
    invoke-static {p2}, LA/n;->u(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p2}, LA/n;->l(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->t(LA/M;Landroid/view/inputmethod/SelectRangeGesture;LA/L;)I

    move-result p1

    goto :goto_0

    :cond_2
    invoke-static {p2}, LA/n;->w(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p2}, LA/n;->h(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3}, LA/x;->e(LA/M;Landroid/view/inputmethod/DeleteRangeGesture;LA/L;)I

    move-result p1

    goto :goto_0

    :cond_3
    invoke-static {p2}, LA/n;->C(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {p2}, LA/n;->j(Ljava/lang/Object;)Landroid/view/inputmethod/JoinOrSplitGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3, p4}, LA/x;->n(LA/M;Landroid/view/inputmethod/JoinOrSplitGesture;LA/L;Lv0/N0;)I

    move-result p1

    goto :goto_0

    :cond_4
    invoke-static {p2}, LA/n;->y(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {p2}, LA/n;->i(Ljava/lang/Object;)Landroid/view/inputmethod/InsertGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3, p4}, LA/x;->k(LA/M;Landroid/view/inputmethod/InsertGesture;LA/L;Lv0/N0;)I

    move-result p1

    goto :goto_0

    :cond_5
    invoke-static {p2}, LA/n;->A(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-static {p2}, LA/n;->k(Ljava/lang/Object;)Landroid/view/inputmethod/RemoveSpaceGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3, p4}, LA/x;->p(LA/M;Landroid/view/inputmethod/RemoveSpaceGesture;LA/L;Lv0/N0;)I

    move-result p1

    goto :goto_0

    :cond_6
    const/4 p1, 0x2

    :goto_0
    return p1
.end method

.method public final j(Ly/b0;Landroid/view/inputmethod/HandwritingGesture;LC/X;Lv0/N0;LD2/c;)I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/b0;",
            "Landroid/view/inputmethod/HandwritingGesture;",
            "LC/X;",
            "Lv0/N0;",
            "LD2/c;",
            ")I"
        }
    .end annotation

    iget-object v3, p1, Ly/b0;->j:LD0/g;

    const/4 v0, 0x3

    if-nez v3, :cond_0

    return v0

    :cond_0
    invoke-virtual {p1}, Ly/b0;->d()Ly/D0;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v1, v1, Ly/D0;->a:LD0/G;

    iget-object v1, v1, LD0/G;->a:LD0/F;

    if-eqz v1, :cond_1

    iget-object v1, v1, LD0/F;->a:LD0/g;

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v3, v1}, LD0/g;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v0

    :cond_2
    invoke-static {p2}, LA/t;->x(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p2}, LA/t;->o(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3, p5}, LA/x;->s(Ly/b0;Landroid/view/inputmethod/SelectGesture;LC/X;LD2/c;)I

    move-result p1

    goto/16 :goto_1

    :cond_3
    invoke-static {p2}, LA/n;->r(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {p2}, LA/n;->g(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, v3, p5}, LA/x;->d(Ly/b0;Landroid/view/inputmethod/DeleteGesture;LD0/g;LD2/c;)I

    move-result p1

    goto :goto_1

    :cond_4
    invoke-static {p2}, LA/n;->u(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {p2}, LA/n;->l(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3, p5}, LA/x;->u(Ly/b0;Landroid/view/inputmethod/SelectRangeGesture;LC/X;LD2/c;)I

    move-result p1

    goto :goto_1

    :cond_5
    invoke-static {p2}, LA/n;->w(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_6

    invoke-static {p2}, LA/n;->h(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, v3, p5}, LA/x;->f(Ly/b0;Landroid/view/inputmethod/DeleteRangeGesture;LD0/g;LD2/c;)I

    move-result p1

    goto :goto_1

    :cond_6
    invoke-static {p2}, LA/n;->C(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_7

    invoke-static {p2}, LA/n;->j(Ljava/lang/Object;)Landroid/view/inputmethod/JoinOrSplitGesture;

    move-result-object v2

    move-object v0, p0

    move-object v1, p1

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, LA/x;->o(Ly/b0;Landroid/view/inputmethod/JoinOrSplitGesture;LD0/g;Lv0/N0;LD2/c;)I

    move-result p1

    goto :goto_1

    :cond_7
    invoke-static {p2}, LA/n;->y(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_8

    invoke-static {p2}, LA/n;->i(Ljava/lang/Object;)Landroid/view/inputmethod/InsertGesture;

    move-result-object p2

    invoke-direct {p0, p1, p2, p4, p5}, LA/x;->l(Ly/b0;Landroid/view/inputmethod/InsertGesture;Lv0/N0;LD2/c;)I

    move-result p1

    goto :goto_1

    :cond_8
    invoke-static {p2}, LA/n;->A(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_9

    invoke-static {p2}, LA/n;->k(Ljava/lang/Object;)Landroid/view/inputmethod/RemoveSpaceGesture;

    move-result-object v2

    move-object v0, p0

    move-object v1, p1

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, LA/x;->q(Ly/b0;Landroid/view/inputmethod/RemoveSpaceGesture;LD0/g;Lv0/N0;LD2/c;)I

    move-result p1

    goto :goto_1

    :cond_9
    const/4 p1, 0x2

    :goto_1
    return p1
.end method
