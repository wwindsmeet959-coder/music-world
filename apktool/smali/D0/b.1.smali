.class public final LD0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LL0/d;

.field public final b:I

.field public final c:J

.field public final d:LE0/A;

.field public final e:Ljava/lang/CharSequence;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LL0/d;IZJ)V
    .locals 24

    move-object/from16 v9, p0

    move-object/from16 v0, p1

    move/from16 v10, p2

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, v9, LD0/b;->a:LL0/d;

    iput v10, v9, LD0/b;->b:I

    move-wide/from16 v11, p4

    iput-wide v11, v9, LD0/b;->c:J

    invoke-static/range {p4 .. p5}, LP0/a;->i(J)I

    move-result v1

    if-nez v1, :cond_29

    invoke-static/range {p4 .. p5}, LP0/a;->j(J)I

    move-result v1

    if-nez v1, :cond_29

    const/4 v13, 0x1

    if-lt v10, v13, :cond_28

    const/4 v14, 0x0

    iget-object v15, v0, LL0/d;->e:LD0/J;

    iget-object v0, v0, LL0/d;->k:Ljava/lang/CharSequence;

    const/4 v1, 0x5

    const/4 v2, 0x4

    if-eqz p3, :cond_2

    iget-object v3, v15, LD0/J;->a:LD0/B;

    iget-wide v3, v3, LD0/B;->h:J

    invoke-static {v14}, Lp3/l;->M(I)J

    move-result-wide v5

    invoke-static {v3, v4, v5, v6}, LP0/m;->a(JJ)Z

    move-result v3

    if-nez v3, :cond_2

    iget-object v3, v15, LD0/J;->a:LD0/B;

    iget-wide v3, v3, LD0/B;->h:J

    sget-wide v5, LP0/m;->c:J

    invoke-static {v3, v4, v5, v6}, LP0/m;->a(JJ)Z

    move-result v3

    if-nez v3, :cond_2

    iget-object v3, v15, LD0/J;->b:LD0/t;

    iget v4, v3, LD0/t;->a:I

    const/high16 v5, -0x80000000

    invoke-static {v4, v5}, LO0/g;->a(II)Z

    move-result v4

    if-nez v4, :cond_2

    iget v3, v3, LD0/t;->a:I

    invoke-static {v3, v1}, LO0/g;->a(II)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-static {v3, v2}, LO0/g;->a(II)Z

    move-result v3

    if-nez v3, :cond_2

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-nez v3, :cond_0

    goto :goto_1

    :cond_0
    instance-of v3, v0, Landroid/text/Spannable;

    if-eqz v3, :cond_1

    check-cast v0, Landroid/text/Spannable;

    goto :goto_0

    :cond_1
    new-instance v3, Landroid/text/SpannableString;

    invoke-direct {v3, v0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    move-object v0, v3

    :goto_0
    new-instance v3, LG0/c;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v4

    sub-int/2addr v4, v13

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v5

    sub-int/2addr v5, v13

    const/16 v6, 0x21

    invoke-interface {v0, v3, v4, v5, v6}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_2
    :goto_1
    iput-object v0, v9, LD0/b;->e:Ljava/lang/CharSequence;

    iget-object v0, v15, LD0/J;->b:LD0/t;

    iget v0, v0, LD0/t;->a:I

    invoke-static {v0, v13}, LO0/g;->a(II)Z

    move-result v3

    const/4 v4, 0x3

    const/4 v5, 0x2

    if-eqz v3, :cond_3

    move/from16 v16, v4

    goto :goto_2

    :cond_3
    invoke-static {v0, v5}, LO0/g;->a(II)Z

    move-result v3

    if-eqz v3, :cond_4

    move/from16 v16, v2

    goto :goto_2

    :cond_4
    invoke-static {v0, v4}, LO0/g;->a(II)Z

    move-result v3

    if-eqz v3, :cond_5

    move/from16 v16, v5

    goto :goto_2

    :cond_5
    invoke-static {v0, v1}, LO0/g;->a(II)Z

    move-result v1

    if-eqz v1, :cond_7

    :cond_6
    move/from16 v16, v14

    goto :goto_2

    :cond_7
    const/4 v1, 0x6

    invoke-static {v0, v1}, LO0/g;->a(II)Z

    move-result v0

    if-eqz v0, :cond_6

    move/from16 v16, v13

    :goto_2
    iget-object v0, v15, LD0/J;->b:LD0/t;

    iget v1, v0, LD0/t;->a:I

    invoke-static {v1, v2}, LO0/g;->a(II)Z

    move-result v17

    iget v1, v0, LD0/t;->h:I

    invoke-static {v1, v5}, Landroid/support/v4/media/session/b;->J(II)Z

    move-result v1

    if-eqz v1, :cond_9

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x20

    if-gt v1, v3, :cond_8

    move/from16 v18, v5

    goto :goto_3

    :cond_8
    move/from16 v18, v2

    goto :goto_3

    :cond_9
    move/from16 v18, v14

    :goto_3
    iget v0, v0, LD0/t;->g:I

    and-int/lit16 v1, v0, 0xff

    invoke-static {v1, v13}, Lm0/d;->I(II)Z

    move-result v3

    if-eqz v3, :cond_b

    :cond_a
    move/from16 v19, v14

    goto :goto_4

    :cond_b
    invoke-static {v1, v5}, Lm0/d;->I(II)Z

    move-result v3

    if-eqz v3, :cond_c

    move/from16 v19, v13

    goto :goto_4

    :cond_c
    invoke-static {v1, v4}, Lm0/d;->I(II)Z

    move-result v1

    if-eqz v1, :cond_a

    move/from16 v19, v5

    :goto_4
    shr-int/lit8 v1, v0, 0x8

    and-int/lit16 v1, v1, 0xff

    invoke-static {v1, v13}, Lp3/d;->w(II)Z

    move-result v3

    if-eqz v3, :cond_e

    :cond_d
    move/from16 v20, v14

    goto :goto_5

    :cond_e
    invoke-static {v1, v5}, Lp3/d;->w(II)Z

    move-result v3

    if-eqz v3, :cond_f

    move/from16 v20, v13

    goto :goto_5

    :cond_f
    invoke-static {v1, v4}, Lp3/d;->w(II)Z

    move-result v3

    if-eqz v3, :cond_10

    move/from16 v20, v5

    goto :goto_5

    :cond_10
    invoke-static {v1, v2}, Lp3/d;->w(II)Z

    move-result v1

    if-eqz v1, :cond_d

    move/from16 v20, v4

    :goto_5
    shr-int/lit8 v0, v0, 0x10

    and-int/lit16 v0, v0, 0xff

    if-ne v0, v13, :cond_12

    :cond_11
    move/from16 v21, v14

    goto :goto_6

    :cond_12
    if-ne v0, v5, :cond_11

    move/from16 v21, v13

    :goto_6
    const/16 v22, 0x0

    if-eqz p3, :cond_13

    sget-object v0, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    move-object/from16 v23, v0

    goto :goto_7

    :cond_13
    move-object/from16 v23, v22

    :goto_7
    move-object/from16 v0, p0

    move/from16 v1, v16

    move/from16 v2, v17

    move-object/from16 v3, v23

    move/from16 v4, p2

    move/from16 v5, v18

    move/from16 v6, v19

    move/from16 v7, v20

    move/from16 v8, v21

    invoke-virtual/range {v0 .. v8}, LD0/b;->a(IILandroid/text/TextUtils$TruncateAt;IIIII)LE0/A;

    move-result-object v0

    if-eqz p3, :cond_18

    invoke-virtual {v0}, LE0/A;->a()I

    move-result v1

    invoke-static/range {p4 .. p5}, LP0/a;->g(J)I

    move-result v2

    if-le v1, v2, :cond_18

    if-le v10, v13, :cond_18

    invoke-static/range {p4 .. p5}, LP0/a;->g(J)I

    move-result v1

    move v2, v14

    :goto_8
    iget v3, v0, LE0/A;->g:I

    if-ge v2, v3, :cond_15

    invoke-virtual {v0, v2}, LE0/A;->e(I)F

    move-result v3

    int-to-float v4, v1

    cmpl-float v3, v3, v4

    if-lez v3, :cond_14

    goto :goto_9

    :cond_14
    add-int/lit8 v2, v2, 0x1

    goto :goto_8

    :cond_15
    move v2, v3

    :goto_9
    if-ltz v2, :cond_17

    iget v1, v9, LD0/b;->b:I

    if-eq v2, v1, :cond_17

    if-ge v2, v13, :cond_16

    move v4, v13

    goto :goto_a

    :cond_16
    move v4, v2

    :goto_a
    move-object/from16 v0, p0

    move/from16 v1, v16

    move/from16 v2, v17

    move-object/from16 v3, v23

    move/from16 v5, v18

    move/from16 v6, v19

    move/from16 v7, v20

    move/from16 v8, v21

    invoke-virtual/range {v0 .. v8}, LD0/b;->a(IILandroid/text/TextUtils$TruncateAt;IIIII)LE0/A;

    move-result-object v0

    :cond_17
    iput-object v0, v9, LD0/b;->d:LE0/A;

    goto :goto_b

    :cond_18
    iput-object v0, v9, LD0/b;->d:LE0/A;

    :goto_b
    iget-object v0, v9, LD0/b;->a:LL0/d;

    iget-object v1, v15, LD0/J;->a:LD0/B;

    iget-object v2, v1, LD0/B;->a:LO0/l;

    invoke-interface {v2}, LO0/l;->c()Lc0/p;

    move-result-object v2

    invoke-virtual/range {p0 .. p0}, LD0/b;->d()F

    move-result v3

    invoke-virtual/range {p0 .. p0}, LD0/b;->b()F

    move-result v4

    invoke-static {v3, v4}, Lp3/d;->m(FF)J

    move-result-wide v3

    iget-object v1, v1, LD0/B;->a:LO0/l;

    invoke-interface {v1}, LO0/l;->a()F

    move-result v1

    iget-object v0, v0, LL0/d;->j:LL0/f;

    invoke-virtual {v0, v2, v3, v4, v1}, LL0/f;->c(Lc0/p;JF)V

    iget-object v0, v9, LD0/b;->d:LE0/A;

    iget-object v1, v0, LE0/A;->f:Landroid/text/Layout;

    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    instance-of v1, v1, Landroid/text/Spanned;

    if-nez v1, :cond_1a

    :cond_19
    move-object/from16 v0, v22

    goto :goto_c

    :cond_1a
    iget-object v0, v0, LE0/A;->f:Landroid/text/Layout;

    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.text.Spanned"

    invoke-static {v2, v1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, Landroid/text/Spanned;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v3

    const/4 v4, -0x1

    const-class v5, LN0/b;

    invoke-interface {v1, v4, v3, v5}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    move-result v3

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-eq v3, v1, :cond_19

    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-static {v2, v1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, Landroid/text/Spanned;

    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    invoke-interface {v1, v14, v0, v5}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LN0/b;

    :goto_c
    if-eqz v0, :cond_1b

    invoke-static {v0}, LE2/l;->g([Ljava/lang/Object;)LE2/b;

    move-result-object v0

    :goto_d
    invoke-virtual {v0}, LE2/b;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1b

    invoke-virtual {v0}, LE2/b;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LN0/b;

    invoke-virtual/range {p0 .. p0}, LD0/b;->d()F

    move-result v2

    invoke-virtual/range {p0 .. p0}, LD0/b;->b()F

    move-result v3

    invoke-static {v2, v3}, Lp3/d;->m(FF)J

    move-result-wide v2

    iget-object v1, v1, LN0/b;->c:LJ/j0;

    new-instance v4, Lb0/f;

    invoke-direct {v4, v2, v3}, Lb0/f;-><init>(J)V

    invoke-virtual {v1, v4}, LJ/j0;->setValue(Ljava/lang/Object;)V

    goto :goto_d

    :cond_1b
    iget-object v0, v9, LD0/b;->e:Ljava/lang/CharSequence;

    instance-of v1, v0, Landroid/text/Spanned;

    if-nez v1, :cond_1c

    sget-object v0, Lr2/t;->d:Lr2/t;

    goto/16 :goto_16

    :cond_1c
    move-object v1, v0

    check-cast v1, Landroid/text/Spanned;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const-class v2, LG0/h;

    invoke-interface {v1, v14, v0, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    new-instance v2, Ljava/util/ArrayList;

    array-length v3, v0

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    array-length v3, v0

    move v4, v14

    :goto_e
    if-ge v4, v3, :cond_27

    aget-object v5, v0, v4

    check-cast v5, LG0/h;

    invoke-interface {v1, v5}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v6

    invoke-interface {v1, v5}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v7

    iget-object v8, v9, LD0/b;->d:LE0/A;

    iget-object v8, v8, LE0/A;->f:Landroid/text/Layout;

    invoke-virtual {v8, v6}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v8

    iget v10, v9, LD0/b;->b:I

    if-lt v8, v10, :cond_1d

    move v10, v13

    goto :goto_f

    :cond_1d
    move v10, v14

    :goto_f
    iget-object v11, v9, LD0/b;->d:LE0/A;

    iget-object v11, v11, LE0/A;->f:Landroid/text/Layout;

    invoke-virtual {v11, v8}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v11

    if-lez v11, :cond_1e

    iget-object v11, v9, LD0/b;->d:LE0/A;

    iget-object v11, v11, LE0/A;->f:Landroid/text/Layout;

    invoke-virtual {v11, v8}, Landroid/text/Layout;->getEllipsisStart(I)I

    move-result v11

    if-le v7, v11, :cond_1e

    move v11, v13

    goto :goto_10

    :cond_1e
    move v11, v14

    :goto_10
    iget-object v12, v9, LD0/b;->d:LE0/A;

    invoke-virtual {v12, v8}, LE0/A;->f(I)I

    move-result v12

    if-le v7, v12, :cond_1f

    move v7, v13

    goto :goto_11

    :cond_1f
    move v7, v14

    :goto_11
    if-nez v11, :cond_26

    if-nez v7, :cond_26

    if-eqz v10, :cond_20

    goto :goto_14

    :cond_20
    iget-object v7, v9, LD0/b;->d:LE0/A;

    iget-object v7, v7, LE0/A;->f:Landroid/text/Layout;

    invoke-virtual {v7, v6}, Landroid/text/Layout;->isRtlCharAt(I)Z

    move-result v7

    if-eqz v7, :cond_21

    sget-object v7, LO0/f;->e:LO0/f;

    goto :goto_12

    :cond_21
    sget-object v7, LO0/f;->d:LO0/f;

    :goto_12
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    const-string v10, "PlaceholderSpan is not laid out yet."

    if-eqz v7, :cond_24

    if-ne v7, v13, :cond_23

    iget-object v7, v9, LD0/b;->d:LE0/A;

    invoke-virtual {v7, v6, v14}, LE0/A;->h(IZ)F

    move-result v6

    iget-boolean v7, v5, LG0/h;->d:Z

    if-eqz v7, :cond_22

    iget v7, v5, LG0/h;->b:I

    int-to-float v7, v7

    sub-float/2addr v6, v7

    goto :goto_13

    :cond_22
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_23
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_24
    iget-object v7, v9, LD0/b;->d:LE0/A;

    invoke-virtual {v7, v6, v14}, LE0/A;->h(IZ)F

    move-result v6

    :goto_13
    iget-boolean v7, v5, LG0/h;->d:Z

    if-eqz v7, :cond_25

    iget v7, v5, LG0/h;->b:I

    int-to-float v7, v7

    add-float/2addr v7, v6

    iget-object v10, v9, LD0/b;->d:LE0/A;

    invoke-virtual {v10, v8}, LE0/A;->d(I)F

    move-result v8

    invoke-virtual {v5}, LG0/h;->b()I

    move-result v10

    int-to-float v10, v10

    sub-float/2addr v8, v10

    invoke-virtual {v5}, LG0/h;->b()I

    move-result v5

    int-to-float v5, v5

    add-float/2addr v5, v8

    new-instance v10, Lb0/d;

    invoke-direct {v10, v6, v8, v7, v5}, Lb0/d;-><init>(FFFF)V

    goto :goto_15

    :cond_25
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_26
    :goto_14
    move-object/from16 v10, v22

    :goto_15
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_e

    :cond_27
    move-object v0, v2

    :goto_16
    iput-object v0, v9, LD0/b;->f:Ljava/lang/Object;

    return-void

    :cond_28
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "maxLines should be greater than 0"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_29
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a(IILandroid/text/TextUtils$TruncateAt;IIIII)LE0/A;
    .locals 17

    move-object/from16 v0, p0

    invoke-virtual/range {p0 .. p0}, LD0/b;->d()F

    move-result v3

    iget-object v1, v0, LD0/b;->a:LL0/d;

    sget-object v2, LL0/b;->a:LL0/a;

    iget-object v2, v1, LL0/d;->e:LD0/J;

    iget-object v2, v2, LD0/J;->c:LD0/w;

    new-instance v16, LE0/A;

    iget-object v2, v0, LD0/b;->e:Ljava/lang/CharSequence;

    iget-object v4, v1, LL0/d;->j:LL0/f;

    iget v7, v1, LL0/d;->o:I

    const/4 v8, 0x0

    iget-object v15, v1, LL0/d;->l:LE0/n;

    move-object/from16 v1, v16

    move/from16 v5, p1

    move-object/from16 v6, p3

    move/from16 v9, p4

    move/from16 v10, p6

    move/from16 v11, p7

    move/from16 v12, p8

    move/from16 v13, p5

    move/from16 v14, p2

    invoke-direct/range {v1 .. v15}, LE0/A;-><init>(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IZIIIIIILE0/n;)V

    return-object v16
.end method

.method public final b()F
    .locals 1

    iget-object v0, p0, LD0/b;->d:LE0/A;

    invoke-virtual {v0}, LE0/A;->a()I

    move-result v0

    int-to-float v0, v0

    return v0
.end method

.method public final c(Lb0/d;ILC/r;)J
    .locals 21

    move/from16 v0, p2

    invoke-static/range {p1 .. p1}, Lc0/p;->D(Lb0/d;)Landroid/graphics/RectF;

    move-result-object v8

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-nez v0, :cond_0

    move v1, v10

    goto :goto_0

    :cond_0
    move v1, v9

    :goto_0
    if-eqz v1, :cond_2

    :cond_1
    move v0, v9

    goto :goto_1

    :cond_2
    if-ne v0, v10, :cond_1

    move v0, v10

    :goto_1
    new-instance v11, LD0/a;

    const/4 v1, 0x0

    move-object/from16 v2, p3

    invoke-direct {v11, v1, v2}, LD0/a;-><init>(ILjava/lang/Object;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x22

    move-object/from16 v12, p0

    iget-object v13, v12, LD0/b;->d:LE0/A;

    if-lt v1, v2, :cond_3

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LE0/b;->a:LE0/b;

    invoke-virtual {v1, v13, v8, v0, v11}, LE0/b;->a(LE0/A;Landroid/graphics/RectF;ILD2/e;)[I

    move-result-object v0

    move v1, v10

    goto/16 :goto_8

    :cond_3
    invoke-virtual {v13}, LE0/A;->c()LD0/p;

    move-result-object v14

    iget-object v15, v13, LE0/A;->f:Landroid/text/Layout;

    if-ne v0, v10, :cond_4

    new-instance v0, LA/A;

    invoke-virtual {v15}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v13}, LE0/A;->j()LF0/f;

    move-result-object v2

    const/4 v3, 0x2

    invoke-direct {v0, v1, v2, v3}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    :goto_2
    move-object v7, v0

    goto :goto_4

    :cond_4
    invoke-virtual {v15}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    const/16 v2, 0x1d

    if-lt v1, v2, :cond_5

    new-instance v1, LF0/c;

    iget-object v2, v13, LE0/A;->a:Landroid/text/TextPaint;

    invoke-direct {v1, v0, v2}, LF0/c;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;)V

    :goto_3
    move-object v0, v1

    goto :goto_2

    :cond_5
    new-instance v1, LF0/d;

    invoke-direct {v1, v0}, LF0/d;-><init>(Ljava/lang/CharSequence;)V

    goto :goto_3

    :goto_4
    iget v0, v8, Landroid/graphics/RectF;->top:F

    float-to-int v0, v0

    invoke-virtual {v15, v0}, Landroid/text/Layout;->getLineForVertical(I)I

    move-result v0

    iget v1, v8, Landroid/graphics/RectF;->top:F

    invoke-virtual {v13, v0}, LE0/A;->e(I)F

    move-result v2

    cmpl-float v1, v1, v2

    const/16 v16, 0x0

    if-lez v1, :cond_6

    add-int/lit8 v0, v0, 0x1

    iget v1, v13, LE0/A;->g:I

    if-lt v0, v1, :cond_6

    :goto_5
    move v1, v10

    move-object/from16 v0, v16

    goto/16 :goto_8

    :cond_6
    move/from16 v17, v0

    iget v0, v8, Landroid/graphics/RectF;->bottom:F

    float-to-int v0, v0

    invoke-virtual {v15, v0}, Landroid/text/Layout;->getLineForVertical(I)I

    move-result v6

    if-nez v6, :cond_7

    iget v0, v8, Landroid/graphics/RectF;->bottom:F

    invoke-virtual {v13, v9}, LE0/A;->g(I)F

    move-result v1

    cmpg-float v0, v0, v1

    if-gez v0, :cond_7

    goto :goto_5

    :cond_7
    const/16 v18, 0x1

    move-object v0, v13

    move-object v1, v15

    move-object v2, v14

    move/from16 v3, v17

    move-object v4, v8

    move-object v5, v7

    move v9, v6

    move-object v6, v11

    move-object/from16 p2, v7

    move/from16 v7, v18

    invoke-static/range {v0 .. v7}, LE0/v;->d(LE0/A;Landroid/text/Layout;LD0/p;ILandroid/graphics/RectF;LF0/e;LD0/a;Z)I

    move-result v0

    move v7, v0

    :goto_6
    move/from16 v6, v17

    const/4 v5, -0x1

    if-ne v7, v5, :cond_8

    if-ge v6, v9, :cond_8

    add-int/lit8 v17, v6, 0x1

    const/4 v7, 0x1

    move-object v0, v13

    move-object v1, v15

    move-object v2, v14

    move/from16 v3, v17

    move-object v4, v8

    move-object/from16 v5, p2

    move-object v6, v11

    invoke-static/range {v0 .. v7}, LE0/v;->d(LE0/A;Landroid/text/Layout;LD0/p;ILandroid/graphics/RectF;LF0/e;LD0/a;Z)I

    move-result v7

    goto :goto_6

    :cond_8
    if-ne v7, v5, :cond_9

    goto :goto_5

    :cond_9
    const/16 v17, 0x0

    move-object v0, v13

    move-object v1, v15

    move-object v2, v14

    move v3, v9

    move-object v4, v8

    move v10, v5

    move-object/from16 v5, p2

    move/from16 v19, v6

    move-object v6, v11

    move/from16 v20, v7

    move/from16 v7, v17

    invoke-static/range {v0 .. v7}, LE0/v;->d(LE0/A;Landroid/text/Layout;LD0/p;ILandroid/graphics/RectF;LF0/e;LD0/a;Z)I

    move-result v0

    move v6, v9

    :goto_7
    if-ne v0, v10, :cond_a

    move/from16 v9, v19

    if-ge v9, v6, :cond_a

    add-int/lit8 v17, v6, -0x1

    const/4 v7, 0x0

    move-object v0, v13

    move-object v1, v15

    move-object v2, v14

    move/from16 v3, v17

    move-object v4, v8

    move-object/from16 v5, p2

    move-object v6, v11

    invoke-static/range {v0 .. v7}, LE0/v;->d(LE0/A;Landroid/text/Layout;LD0/p;ILandroid/graphics/RectF;LF0/e;LD0/a;Z)I

    move-result v0

    move/from16 v19, v9

    move/from16 v6, v17

    goto :goto_7

    :cond_a
    if-ne v0, v10, :cond_b

    move-object/from16 v0, v16

    const/4 v1, 0x1

    goto :goto_8

    :cond_b
    const/4 v1, 0x1

    add-int/lit8 v7, v20, 0x1

    move-object/from16 v2, p2

    invoke-interface {v2, v7}, LF0/e;->n(I)I

    move-result v3

    sub-int/2addr v0, v1

    invoke-interface {v2, v0}, LF0/e;->p(I)I

    move-result v0

    filled-new-array {v3, v0}, [I

    move-result-object v0

    :goto_8
    if-nez v0, :cond_c

    sget-wide v0, LD0/I;->b:J

    return-wide v0

    :cond_c
    const/4 v2, 0x0

    aget v2, v0, v2

    aget v0, v0, v1

    invoke-static {v2, v0}, Lm0/d;->p(II)J

    move-result-wide v0

    return-wide v0
.end method

.method public final d()F
    .locals 2

    iget-wide v0, p0, LD0/b;->c:J

    invoke-static {v0, v1}, LP0/a;->h(J)I

    move-result v0

    int-to-float v0, v0

    return v0
.end method

.method public final e(Lc0/r;)V
    .locals 5

    invoke-static {p1}, Lc0/d;->a(Lc0/r;)Landroid/graphics/Canvas;

    move-result-object p1

    iget-object v0, p0, LD0/b;->d:LE0/A;

    iget-boolean v1, v0, LE0/A;->d:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    invoke-virtual {p0}, LD0/b;->d()F

    move-result v1

    invoke-virtual {p0}, LD0/b;->b()F

    move-result v3

    invoke-virtual {p1, v2, v2, v1, v3}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    :cond_0
    iget-object v1, v0, LE0/A;->p:Landroid/graphics/Rect;

    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    iget v1, v0, LE0/A;->h:I

    if-eqz v1, :cond_2

    int-to-float v3, v1

    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    :cond_2
    sget-object v3, LE0/B;->a:LE0/z;

    iput-object p1, v3, LE0/z;->a:Landroid/graphics/Canvas;

    iget-object v4, v0, LE0/A;->f:Landroid/text/Layout;

    invoke-virtual {v4, v3}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    if-eqz v1, :cond_3

    const/4 v3, -0x1

    int-to-float v3, v3

    int-to-float v1, v1

    mul-float/2addr v3, v1

    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    :cond_3
    :goto_0
    iget-boolean v0, v0, LE0/A;->d:Z

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    :cond_4
    return-void
.end method

.method public final f(Lc0/r;JLc0/O;LO0/h;Le0/c;I)V
    .locals 3

    iget-object v0, p0, LD0/b;->a:LL0/d;

    iget-object v1, v0, LL0/d;->j:LL0/f;

    iget v2, v1, LL0/f;->c:I

    invoke-virtual {v1, p2, p3}, LL0/f;->d(J)V

    invoke-virtual {v1, p4}, LL0/f;->f(Lc0/O;)V

    invoke-virtual {v1, p5}, LL0/f;->g(LO0/h;)V

    invoke-virtual {v1, p6}, LL0/f;->e(Le0/c;)V

    invoke-virtual {v1, p7}, LL0/f;->b(I)V

    invoke-virtual {p0, p1}, LD0/b;->e(Lc0/r;)V

    iget-object p1, v0, LL0/d;->j:LL0/f;

    invoke-virtual {p1, v2}, LL0/f;->b(I)V

    return-void
.end method

.method public final g(Lc0/r;Lc0/p;FLc0/O;LO0/h;Le0/c;I)V
    .locals 4

    iget-object v0, p0, LD0/b;->a:LL0/d;

    iget-object v0, v0, LL0/d;->j:LL0/f;

    iget v1, v0, LL0/f;->c:I

    invoke-virtual {p0}, LD0/b;->d()F

    move-result v2

    invoke-virtual {p0}, LD0/b;->b()F

    move-result v3

    invoke-static {v2, v3}, Lp3/d;->m(FF)J

    move-result-wide v2

    invoke-virtual {v0, p2, v2, v3, p3}, LL0/f;->c(Lc0/p;JF)V

    invoke-virtual {v0, p4}, LL0/f;->f(Lc0/O;)V

    invoke-virtual {v0, p5}, LL0/f;->g(LO0/h;)V

    invoke-virtual {v0, p6}, LL0/f;->e(Le0/c;)V

    invoke-virtual {v0, p7}, LL0/f;->b(I)V

    invoke-virtual {p0, p1}, LD0/b;->e(Lc0/r;)V

    invoke-virtual {v0, v1}, LL0/f;->b(I)V

    return-void
.end method
