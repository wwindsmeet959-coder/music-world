.class public final LD0/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD0/s;
.implements Lq2/f;


# instance fields
.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 72
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 73
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, LD0/p;->d:Ljava/lang/Object;

    .line 74
    const-string v0, "GET"

    iput-object v0, p0, LD0/p;->f:Ljava/lang/Object;

    .line 75
    new-instance v0, LE2/z;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LE2/z;-><init>(IZ)V

    iput-object v0, p0, LD0/p;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LD0/g;LD0/J;Ljava/util/List;LP0/b;LI0/k;)V
    .locals 32

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v1, v0, LD0/p;->e:Ljava/lang/Object;

    move-object/from16 v3, p3

    .line 3
    iput-object v3, v0, LD0/p;->f:Ljava/lang/Object;

    .line 4
    sget-object v3, Lq2/g;->e:Lq2/g;

    new-instance v4, LD0/o;

    const/4 v5, 0x1

    invoke-direct {v4, v0, v5}, LD0/o;-><init>(LD0/p;I)V

    invoke-static {v3, v4}, Lq2/a;->c(Lq2/g;LD2/a;)Lq2/f;

    move-result-object v4

    iput-object v4, v0, LD0/p;->g:Ljava/lang/Object;

    .line 5
    new-instance v4, LD0/o;

    const/4 v6, 0x0

    invoke-direct {v4, v0, v6}, LD0/o;-><init>(LD0/p;I)V

    invoke-static {v3, v4}, Lq2/a;->c(Lq2/g;LD2/a;)Lq2/f;

    move-result-object v3

    iput-object v3, v0, LD0/p;->h:Ljava/lang/Object;

    .line 6
    sget-object v3, LD0/h;->a:LD0/g;

    .line 7
    iget-object v3, v1, LD0/g;->a:Ljava/lang/String;

    .line 8
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    .line 9
    iget-object v4, v1, LD0/g;->c:Ljava/util/List;

    if-nez v4, :cond_0

    sget-object v4, Lr2/t;->d:Lr2/t;

    .line 10
    :cond_0
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 11
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v8

    move v9, v6

    move v10, v9

    :goto_0
    iget-object v11, v2, LD0/J;->b:LD0/t;

    if-ge v9, v8, :cond_2

    .line 12
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    .line 13
    check-cast v12, LD0/e;

    .line 14
    iget-object v13, v12, LD0/e;->a:Ljava/lang/Object;

    .line 15
    check-cast v13, LD0/t;

    .line 16
    iget v14, v12, LD0/e;->b:I

    if-eq v14, v10, :cond_1

    .line 17
    new-instance v15, LD0/e;

    invoke-direct {v15, v11, v10, v14}, LD0/e;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    :cond_1
    new-instance v10, LD0/e;

    invoke-virtual {v11, v13}, LD0/t;->a(LD0/t;)LD0/t;

    move-result-object v11

    iget v12, v12, LD0/e;->c:I

    invoke-direct {v10, v11, v14, v12}, LD0/e;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/2addr v9, v5

    move v10, v12

    goto :goto_0

    :cond_2
    if-eq v10, v3, :cond_3

    .line 19
    new-instance v4, LD0/e;

    invoke-direct {v4, v11, v10, v3}, LD0/e;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    :cond_3
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_4

    .line 21
    new-instance v3, LD0/e;

    invoke-direct {v3, v11, v6, v6}, LD0/e;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    :cond_4
    new-instance v3, Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v4

    move v8, v6

    :goto_1
    if-ge v8, v4, :cond_b

    .line 24
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    .line 25
    check-cast v9, LD0/e;

    .line 26
    iget v10, v9, LD0/e;->b:I

    .line 27
    new-instance v12, LD0/g;

    .line 28
    iget v13, v9, LD0/e;->c:I

    if-eq v10, v13, :cond_5

    iget-object v14, v1, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v14, v10, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v14

    const-string v15, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    invoke-static {v15, v14}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_2

    :cond_5
    const-string v14, ""

    .line 29
    :goto_2
    invoke-static {v1, v10, v13}, LD0/h;->b(LD0/g;II)Ljava/util/List;

    move-result-object v10

    const/4 v15, 0x0

    .line 30
    invoke-direct {v12, v14, v10, v15, v15}, LD0/g;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 31
    iget-object v10, v9, LD0/e;->a:Ljava/lang/Object;

    check-cast v10, LD0/t;

    .line 32
    iget v15, v10, LD0/t;->b:I

    const/high16 v6, -0x80000000

    .line 33
    invoke-static {v15, v6}, LO0/i;->a(II)Z

    move-result v6

    if-nez v6, :cond_6

    move-object/from16 v30, v3

    move/from16 v29, v4

    move-object/from16 v27, v7

    move/from16 v28, v8

    move-object/from16 v31, v14

    goto :goto_3

    .line 34
    :cond_6
    iget v6, v11, LD0/t;->b:I

    .line 35
    new-instance v26, LD0/t;

    iget v15, v10, LD0/t;->h:I

    iget-object v5, v10, LD0/t;->i:LO0/o;

    iget v1, v10, LD0/t;->a:I

    move-object/from16 v27, v7

    move/from16 v28, v8

    iget-wide v7, v10, LD0/t;->c:J

    move/from16 v29, v4

    iget-object v4, v10, LD0/t;->d:LO0/n;

    move-object/from16 v30, v3

    iget-object v3, v10, LD0/t;->e:LD0/v;

    move-object/from16 v31, v14

    iget-object v14, v10, LD0/t;->f:LO0/e;

    iget v10, v10, LD0/t;->g:I

    move/from16 v24, v15

    move-object/from16 v15, v26

    move/from16 v16, v1

    move/from16 v17, v6

    move-wide/from16 v18, v7

    move-object/from16 v20, v4

    move-object/from16 v21, v3

    move-object/from16 v22, v14

    move/from16 v23, v10

    move-object/from16 v25, v5

    invoke-direct/range {v15 .. v25}, LD0/t;-><init>(IIJLO0/n;LD0/v;LO0/e;IILO0/o;)V

    move-object/from16 v10, v26

    .line 36
    :goto_3
    new-instance v1, LD0/r;

    .line 37
    new-instance v3, LD0/J;

    .line 38
    invoke-virtual {v11, v10}, LD0/t;->a(LD0/t;)LD0/t;

    move-result-object v4

    .line 39
    iget-object v5, v2, LD0/J;->a:LD0/B;

    invoke-direct {v3, v5, v4}, LD0/J;-><init>(LD0/B;LD0/t;)V

    .line 40
    invoke-virtual {v12}, LD0/g;->b()Ljava/util/List;

    move-result-object v18

    .line 41
    iget-object v4, v0, LD0/p;->f:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    .line 42
    new-instance v5, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    const/4 v7, 0x0

    :goto_4
    iget v8, v9, LD0/e;->b:I

    if-ge v7, v6, :cond_8

    .line 44
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    .line 45
    move-object v12, v10

    check-cast v12, LD0/e;

    .line 46
    iget v14, v12, LD0/e;->b:I

    .line 47
    iget v12, v12, LD0/e;->c:I

    invoke-static {v8, v13, v14, v12}, LD0/h;->c(IIII)Z

    move-result v8

    if-eqz v8, :cond_7

    .line 48
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    const/4 v8, 0x1

    add-int/2addr v7, v8

    goto :goto_4

    .line 49
    :cond_8
    new-instance v4, Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 50
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v7, 0x0

    :goto_5
    if-ge v7, v6, :cond_a

    .line 51
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    .line 52
    check-cast v9, LD0/e;

    .line 53
    iget v10, v9, LD0/e;->b:I

    if-gt v8, v10, :cond_9

    .line 54
    iget v12, v9, LD0/e;->c:I

    if-gt v12, v13, :cond_9

    .line 55
    new-instance v14, LD0/e;

    sub-int/2addr v10, v8

    sub-int/2addr v12, v8

    iget-object v9, v9, LD0/e;->a:Ljava/lang/Object;

    invoke-direct {v14, v9, v10, v12}, LD0/e;-><init>(Ljava/lang/Object;II)V

    .line 56
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v9, 0x1

    add-int/2addr v7, v9

    goto :goto_5

    .line 57
    :cond_9
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "placeholder can not overlap with paragraph."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 58
    :cond_a
    new-instance v5, LL0/d;

    move-object v15, v5

    move-object/from16 v16, v31

    move-object/from16 v17, v3

    move-object/from16 v19, v4

    move-object/from16 v20, p5

    move-object/from16 v21, p4

    invoke-direct/range {v15 .. v21}, LL0/d;-><init>(Ljava/lang/String;LD0/J;Ljava/util/List;Ljava/util/List;LI0/k;LP0/b;)V

    .line 59
    invoke-direct {v1, v5, v8, v13}, LD0/r;-><init>(LL0/d;II)V

    move-object/from16 v3, v30

    .line 60
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v1, 0x1

    add-int/lit8 v8, v28, 0x1

    move v5, v1

    move-object/from16 v7, v27

    move/from16 v4, v29

    const/4 v6, 0x0

    move-object/from16 v1, p1

    goto/16 :goto_1

    .line 61
    :cond_b
    iput-object v3, v0, LD0/p;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    .line 62
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 63
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LD0/p;->e:Ljava/lang/Object;

    .line 64
    sget-object p1, LS1/d;->a:LP1/c;

    .line 65
    iput-object p1, p0, LD0/p;->f:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 66
    iput-object p1, p0, LD0/p;->g:Ljava/lang/Object;

    .line 67
    iput-object p1, p0, LD0/p;->h:Ljava/lang/Object;

    .line 68
    new-instance p1, LS1/i;

    .line 69
    sget-object v5, LH1/j;->d:LH1/j;

    const/4 v3, 0x1

    const/4 v4, 0x4

    const/4 v1, 0x1

    const/4 v2, 0x1

    move-object v0, p1

    .line 70
    invoke-direct/range {v0 .. v5}, LS1/i;-><init>(ZZZILH1/j;)V

    .line 71
    iput-object p1, p0, LD0/p;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()F
    .locals 1

    iget-object v0, p0, LD0/p;->g:Ljava/lang/Object;

    invoke-interface {v0}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    return v0
.end method

.method public b()Z
    .locals 5

    iget-object v0, p0, LD0/p;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD0/r;

    iget-object v4, v4, LD0/r;->a:LL0/d;

    invoke-virtual {v4}, LL0/d;->b()Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v2, 0x1

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    return v2
.end method

.method public c()F
    .locals 1

    iget-object v0, p0, LD0/p;->h:Ljava/lang/Object;

    invoke-interface {v0}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    return v0
.end method

.method public d(LJ1/f;Ljava/lang/Class;)V
    .locals 2

    iget-object v0, p0, LD0/p;->g:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, Lq2/i;

    invoke-direct {v1, p1, p2}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public e(LM1/a;Ljava/lang/Class;)V
    .locals 2

    iget-object v0, p0, LD0/p;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, Lq2/i;

    invoke-direct {v1, p1, p2}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public f(I)Ljava/text/Bidi;
    .locals 14

    iget-object v0, p0, LD0/p;->g:Ljava/lang/Object;

    check-cast v0, [Z

    aget-boolean v1, v0, p1

    iget-object v2, p0, LD0/p;->f:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    if-eqz v1, :cond_0

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/text/Bidi;

    return-object p1

    :cond_0
    iget-object v1, p0, LD0/p;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    const/4 v3, 0x0

    if-nez p1, :cond_1

    move v4, v3

    goto :goto_0

    :cond_1
    add-int/lit8 v4, p1, -0x1

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    :goto_0
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    sub-int v10, v1, v4

    iget-object v5, p0, LD0/p;->h:Ljava/lang/Object;

    check-cast v5, [C

    if-eqz v5, :cond_3

    array-length v6, v5

    if-ge v6, v10, :cond_2

    goto :goto_2

    :cond_2
    :goto_1
    move-object v12, v5

    goto :goto_3

    :cond_3
    :goto_2
    new-array v5, v10, [C

    goto :goto_1

    :goto_3
    iget-object v5, p0, LD0/p;->e:Ljava/lang/Object;

    check-cast v5, Landroid/text/Layout;

    invoke-virtual {v5}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v6

    invoke-static {v6, v4, v1, v12, v3}, Landroid/text/TextUtils;->getChars(Ljava/lang/CharSequence;II[CI)V

    invoke-static {v12, v3, v10}, Ljava/text/Bidi;->requiresBidi([CII)Z

    move-result v1

    const/4 v4, 0x1

    const/4 v13, 0x0

    if-eqz v1, :cond_5

    invoke-virtual {p0, p1}, LD0/p;->m(I)I

    move-result v1

    invoke-virtual {v5, v1}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v1

    invoke-virtual {v5, v1}, Landroid/text/Layout;->getParagraphDirection(I)I

    move-result v1

    const/4 v5, -0x1

    if-ne v1, v5, :cond_4

    move v11, v4

    goto :goto_4

    :cond_4
    move v11, v3

    :goto_4
    new-instance v1, Ljava/text/Bidi;

    const/4 v9, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v5, v1

    move-object v6, v12

    invoke-direct/range {v5 .. v11}, Ljava/text/Bidi;-><init>([CI[BIII)V

    invoke-virtual {v1}, Ljava/text/Bidi;->getRunCount()I

    move-result v3

    if-ne v3, v4, :cond_6

    :cond_5
    move-object v1, v13

    :cond_6
    invoke-virtual {v2, p1, v1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    aput-boolean v4, v0, p1

    if-eqz v1, :cond_8

    iget-object p1, p0, LD0/p;->h:Ljava/lang/Object;

    check-cast p1, [C

    if-ne v12, p1, :cond_7

    move-object v12, v13

    goto :goto_5

    :cond_7
    move-object v12, p1

    :cond_8
    :goto_5
    iput-object v12, p0, LD0/p;->h:Ljava/lang/Object;

    return-object v1
.end method

.method public g()LF1/l;
    .locals 15

    new-instance v8, LF1/l;

    iget-object v0, p0, LD0/p;->f:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LP1/c;

    iget-object v0, p0, LD0/p;->g:Ljava/lang/Object;

    check-cast v0, Lq2/n;

    if-nez v0, :cond_0

    new-instance v0, LF1/d;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LF1/d;-><init>(LD0/p;I)V

    invoke-static {v0}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object v0

    :cond_0
    move-object v3, v0

    iget-object v0, p0, LD0/p;->h:Ljava/lang/Object;

    check-cast v0, Lq2/n;

    if-nez v0, :cond_1

    new-instance v0, LF1/d;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LF1/d;-><init>(LD0/p;I)V

    invoke-static {v0}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object v0

    :cond_1
    move-object v4, v0

    new-instance v0, LF1/e;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LF1/e;-><init>(I)V

    invoke-static {v0}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object v5

    new-instance v6, LF1/b;

    sget-object v14, Lr2/t;->d:Lr2/t;

    move-object v9, v6

    move-object v10, v14

    move-object v11, v14

    move-object v12, v14

    move-object v13, v14

    invoke-direct/range {v9 .. v14}, LF1/b;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    iget-object v0, p0, LD0/p;->d:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, LS1/i;

    iget-object v0, p0, LD0/p;->e:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroid/content/Context;

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, LF1/l;-><init>(Landroid/content/Context;LP1/c;Lq2/n;Lq2/n;Lq2/n;LF1/b;LS1/i;)V

    return-object v8
.end method

.method public getValue()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LD0/p;->d:Ljava/lang/Object;

    check-cast v0, Landroidx/lifecycle/T;

    if-nez v0, :cond_0

    iget-object v0, p0, LD0/p;->f:Ljava/lang/Object;

    check-cast v0, LT1/q;

    iget-object v0, v0, LT1/q;->f:Lcom/ar/music/app/MainActivity;

    invoke-virtual {v0}, Lc/l;->d()LP1/n;

    move-result-object v0

    iget-object v1, p0, LD0/p;->g:Ljava/lang/Object;

    check-cast v1, LT1/q;

    invoke-virtual {v1}, LT1/q;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/V;

    iget-object v2, p0, LD0/p;->h:Ljava/lang/Object;

    check-cast v2, LT1/q;

    iget-object v2, v2, LT1/q;->f:Lcom/ar/music/app/MainActivity;

    invoke-virtual {v2}, Lc/l;->c()Lr1/d;

    move-result-object v2

    const-string v3, "factory"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v3, Landroidx/lifecycle/X;

    invoke-direct {v3, v0, v1, v2}, Landroidx/lifecycle/X;-><init>(LP1/n;Landroidx/lifecycle/V;Lr1/c;)V

    iget-object v0, p0, LD0/p;->e:Ljava/lang/Object;

    check-cast v0, LE2/f;

    invoke-virtual {v3, v0}, Landroidx/lifecycle/X;->a(LE2/f;)Landroidx/lifecycle/T;

    move-result-object v0

    iput-object v0, p0, LD0/p;->d:Ljava/lang/Object;

    :cond_0
    return-object v0
.end method

.method public h()Lh3/u;
    .locals 7

    iget-object v0, p0, LD0/p;->e:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lh3/o;

    if-eqz v2, :cond_1

    iget-object v0, p0, LD0/p;->f:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    iget-object v0, p0, LD0/p;->g:Ljava/lang/Object;

    check-cast v0, LE2/z;

    invoke-virtual {v0}, LE2/z;->e()Lh3/m;

    move-result-object v4

    iget-object v0, p0, LD0/p;->h:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LF0/f;

    iget-object v0, p0, LD0/p;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    sget-object v1, Li3/b;->a:[B

    const-string v1, "<this>"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v0, Lr2/u;->d:Lr2/u;

    :goto_0
    move-object v6, v0

    goto :goto_1

    :cond_0
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1, v0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    const-string v1, "{\n    Collections.unmodi\u2026(LinkedHashMap(this))\n  }"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :goto_1
    new-instance v0, Lh3/u;

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Lh3/u;-><init>(Lh3/o;Ljava/lang/String;Lh3/m;LF0/f;Ljava/util/Map;)V

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "url == null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public i(Lh3/c;)V
    .locals 2

    const-string v0, "cacheControl"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Lh3/c;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const-string v1, "Cache-Control"

    if-nez v0, :cond_0

    iget-object p1, p0, LD0/p;->g:Ljava/lang/Object;

    check-cast p1, LE2/z;

    invoke-virtual {p1, v1}, LE2/z;->p(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v1, p1}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public j(IZ)F
    .locals 2

    iget-object v0, p0, LD0/p;->e:Ljava/lang/Object;

    check-cast v0, Landroid/text/Layout;

    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v1

    if-le p1, v1, :cond_0

    move p1, v1

    :cond_0
    if-eqz p2, :cond_1

    invoke-virtual {v0, p1}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result p1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getSecondaryHorizontal(I)F

    move-result p1

    :goto_0
    return p1
.end method

.method public k(ZIZ)F
    .locals 17

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    if-nez v3, :cond_0

    invoke-virtual {v0, v2, v1}, LD0/p;->j(IZ)F

    move-result v1

    return v1

    :cond_0
    iget-object v4, v0, LD0/p;->e:Ljava/lang/Object;

    check-cast v4, Landroid/text/Layout;

    invoke-static {v4, v2, v3}, LE0/v;->c(Landroid/text/Layout;IZ)I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/text/Layout;->getLineStart(I)I

    move-result v6

    invoke-virtual {v4, v5}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v7

    if-eq v2, v6, :cond_1

    if-eq v2, v7, :cond_1

    invoke-virtual {v0, v2, v1}, LD0/p;->j(IZ)F

    move-result v1

    return v1

    :cond_1
    if-eqz v2, :cond_22

    invoke-virtual {v4}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v8

    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    move-result v8

    if-ne v2, v8, :cond_2

    goto/16 :goto_12

    :cond_2
    invoke-virtual {v0, v2, v3}, LD0/p;->l(IZ)I

    move-result v3

    invoke-virtual {v0, v3}, LD0/p;->m(I)I

    move-result v8

    invoke-virtual {v4, v8}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v8

    invoke-virtual {v4, v8}, Landroid/text/Layout;->getParagraphDirection(I)I

    move-result v8

    const/4 v10, -0x1

    const/4 v11, 0x1

    if-ne v8, v10, :cond_3

    move v8, v11

    goto :goto_0

    :cond_3
    const/4 v8, 0x0

    :goto_0
    invoke-virtual {v0, v7, v6}, LD0/p;->o(II)I

    move-result v7

    invoke-virtual {v0, v3}, LD0/p;->m(I)I

    move-result v12

    sub-int v13, v6, v12

    sub-int v12, v7, v12

    invoke-virtual {v0, v3}, LD0/p;->f(I)Ljava/text/Bidi;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {v3, v13, v12}, Ljava/text/Bidi;->createLineBidi(II)Ljava/text/Bidi;

    move-result-object v3

    goto :goto_1

    :cond_4
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_5

    invoke-virtual {v3}, Ljava/text/Bidi;->getRunCount()I

    move-result v12

    if-ne v12, v11, :cond_6

    :cond_5
    const/4 v10, 0x0

    goto/16 :goto_e

    :cond_6
    invoke-virtual {v3}, Ljava/text/Bidi;->getRunCount()I

    move-result v12

    new-array v13, v12, [LE0/m;

    const/4 v14, 0x0

    :goto_2
    if-ge v14, v12, :cond_8

    new-instance v15, LE0/m;

    invoke-virtual {v3, v14}, Ljava/text/Bidi;->getRunStart(I)I

    move-result v16

    add-int v10, v16, v6

    invoke-virtual {v3, v14}, Ljava/text/Bidi;->getRunLimit(I)I

    move-result v16

    add-int v9, v16, v6

    invoke-virtual {v3, v14}, Ljava/text/Bidi;->getRunLevel(I)I

    move-result v16

    rem-int/lit8 v0, v16, 0x2

    if-ne v0, v11, :cond_7

    move v0, v11

    goto :goto_3

    :cond_7
    const/4 v0, 0x0

    :goto_3
    invoke-direct {v15, v10, v9, v0}, LE0/m;-><init>(IIZ)V

    aput-object v15, v13, v14

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v0, p0

    const/4 v10, -0x1

    goto :goto_2

    :cond_8
    invoke-virtual {v3}, Ljava/text/Bidi;->getRunCount()I

    move-result v0

    new-array v9, v0, [B

    const/4 v10, 0x0

    :goto_4
    if-ge v10, v0, :cond_9

    invoke-virtual {v3, v10}, Ljava/text/Bidi;->getRunLevel(I)I

    move-result v14

    int-to-byte v14, v14

    aput-byte v14, v9, v10

    add-int/lit8 v10, v10, 0x1

    goto :goto_4

    :cond_9
    const/4 v10, 0x0

    invoke-static {v9, v10, v13, v10, v12}, Ljava/text/Bidi;->reorderVisually([BI[Ljava/lang/Object;II)V

    if-ne v2, v6, :cond_12

    move v0, v10

    :goto_5
    if-ge v0, v12, :cond_b

    aget-object v3, v13, v0

    iget v3, v3, LE0/m;->a:I

    if-ne v3, v2, :cond_a

    goto :goto_6

    :cond_a
    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    :cond_b
    const/4 v0, -0x1

    :goto_6
    aget-object v2, v13, v0

    if-nez v1, :cond_d

    iget-boolean v1, v2, LE0/m;->c:Z

    if-ne v8, v1, :cond_c

    goto :goto_7

    :cond_c
    move v9, v8

    goto :goto_8

    :cond_d
    :goto_7
    if-nez v8, :cond_e

    move v9, v11

    goto :goto_8

    :cond_e
    move v9, v10

    :goto_8
    if-nez v0, :cond_f

    if-eqz v9, :cond_f

    invoke-virtual {v4, v5}, Landroid/text/Layout;->getLineLeft(I)F

    move-result v0

    return v0

    :cond_f
    sub-int/2addr v12, v11

    if-ne v0, v12, :cond_10

    if-nez v9, :cond_10

    invoke-virtual {v4, v5}, Landroid/text/Layout;->getLineRight(I)F

    move-result v0

    return v0

    :cond_10
    if-eqz v9, :cond_11

    sub-int/2addr v0, v11

    aget-object v0, v13, v0

    iget v0, v0, LE0/m;->a:I

    invoke-virtual {v4, v0}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v0

    return v0

    :cond_11
    add-int/2addr v0, v11

    aget-object v0, v13, v0

    iget v0, v0, LE0/m;->a:I

    invoke-virtual {v4, v0}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v0

    return v0

    :cond_12
    if-le v2, v7, :cond_13

    move-object/from16 v0, p0

    invoke-virtual {v0, v2, v6}, LD0/p;->o(II)I

    move-result v2

    goto :goto_9

    :cond_13
    move-object/from16 v0, p0

    :goto_9
    move v3, v10

    :goto_a
    if-ge v3, v12, :cond_15

    aget-object v6, v13, v3

    iget v6, v6, LE0/m;->b:I

    if-ne v6, v2, :cond_14

    goto :goto_b

    :cond_14
    add-int/lit8 v3, v3, 0x1

    goto :goto_a

    :cond_15
    const/4 v3, -0x1

    :goto_b
    aget-object v2, v13, v3

    if-nez v1, :cond_18

    iget-boolean v1, v2, LE0/m;->c:Z

    if-ne v8, v1, :cond_16

    goto :goto_c

    :cond_16
    if-nez v8, :cond_17

    move v9, v11

    goto :goto_d

    :cond_17
    move v9, v10

    goto :goto_d

    :cond_18
    :goto_c
    move v9, v8

    :goto_d
    if-nez v3, :cond_19

    if-eqz v9, :cond_19

    invoke-virtual {v4, v5}, Landroid/text/Layout;->getLineLeft(I)F

    move-result v1

    return v1

    :cond_19
    sub-int/2addr v12, v11

    if-ne v3, v12, :cond_1a

    if-nez v9, :cond_1a

    invoke-virtual {v4, v5}, Landroid/text/Layout;->getLineRight(I)F

    move-result v1

    return v1

    :cond_1a
    if-eqz v9, :cond_1b

    sub-int/2addr v3, v11

    aget-object v1, v13, v3

    iget v1, v1, LE0/m;->b:I

    invoke-virtual {v4, v1}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v1

    return v1

    :cond_1b
    add-int/2addr v3, v11

    aget-object v1, v13, v3

    iget v1, v1, LE0/m;->b:I

    invoke-virtual {v4, v1}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v1

    return v1

    :goto_e
    invoke-virtual {v4, v6}, Landroid/text/Layout;->isRtlCharAt(I)Z

    move-result v3

    if-nez v1, :cond_1c

    if-ne v8, v3, :cond_1e

    :cond_1c
    if-nez v8, :cond_1d

    move v8, v11

    goto :goto_f

    :cond_1d
    move v8, v10

    :cond_1e
    :goto_f
    if-ne v2, v6, :cond_1f

    move v9, v8

    goto :goto_10

    :cond_1f
    if-nez v8, :cond_20

    move v9, v11

    goto :goto_10

    :cond_20
    move v9, v10

    :goto_10
    if-eqz v9, :cond_21

    invoke-virtual {v4, v5}, Landroid/text/Layout;->getLineLeft(I)F

    move-result v1

    goto :goto_11

    :cond_21
    invoke-virtual {v4, v5}, Landroid/text/Layout;->getLineRight(I)F

    move-result v1

    :goto_11
    return v1

    :cond_22
    :goto_12
    invoke-virtual {v0, v2, v1}, LD0/p;->j(IZ)F

    move-result v1

    return v1
.end method

.method public l(IZ)I
    .locals 2

    iget-object v0, p0, LD0/p;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, Lr2/m;->s(Ljava/util/ArrayList;Ljava/lang/Comparable;)I

    move-result v1

    if-gez v1, :cond_0

    add-int/lit8 v1, v1, 0x1

    neg-int v1, v1

    goto :goto_0

    :cond_0
    add-int/lit8 v1, v1, 0x1

    :goto_0
    if-eqz p2, :cond_1

    if-lez v1, :cond_1

    add-int/lit8 p2, v1, -0x1

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1

    return p2

    :cond_1
    return v1
.end method

.method public m(I)I
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LD0/p;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    add-int/lit8 p1, p1, -0x1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    :goto_0
    return p1
.end method

.method public n(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LD0/p;->g:Ljava/lang/Object;

    check-cast v0, LE2/z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Le1/f;->g(Ljava/lang/String;)V

    invoke-static {p2, p1}, Le1/f;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, p1}, LE2/z;->p(Ljava/lang/String;)V

    invoke-virtual {v0, p1, p2}, LE2/z;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public o(II)I
    .locals 2

    :goto_0
    if-le p1, p2, :cond_2

    iget-object v0, p0, LD0/p;->e:Ljava/lang/Object;

    check-cast v0, Landroid/text/Layout;

    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    add-int/lit8 v1, p1, -0x1

    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    const/16 v1, 0x20

    if-eq v0, v1, :cond_1

    const/16 v1, 0xa

    if-eq v0, v1, :cond_1

    const/16 v1, 0x1680

    if-eq v0, v1, :cond_1

    const/16 v1, 0x2000

    invoke-static {v0, v1}, LE2/l;->f(II)I

    move-result v1

    if-ltz v1, :cond_0

    const/16 v1, 0x200a

    invoke-static {v0, v1}, LE2/l;->f(II)I

    move-result v1

    if-gtz v1, :cond_0

    const/16 v1, 0x2007

    if-ne v0, v1, :cond_1

    :cond_0
    const/16 v1, 0x205f

    if-eq v0, v1, :cond_1

    const/16 v1, 0x3000

    if-ne v0, v1, :cond_2

    :cond_1
    add-int/lit8 p1, p1, -0x1

    goto :goto_0

    :cond_2
    return p1
.end method

.method public p(Ljava/lang/String;LF0/f;)V
    .locals 2

    const-string v0, "method"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_3

    const-string v0, "method "

    if-nez p2, :cond_1

    const-string v1, "POST"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "PUT"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "PATCH"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "PROPPATCH"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "REPORT"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const-string p2, " must have a request body."

    invoke-static {v0, p1, p2}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1
    invoke-static {p1}, Lr2/x;->p(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    :goto_0
    iput-object p1, p0, LD0/p;->f:Ljava/lang/Object;

    iput-object p2, p0, LD0/p;->h:Ljava/lang/Object;

    return-void

    :cond_2
    const-string p2, " must not have a request body."

    invoke-static {v0, p1, p2}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "method.isEmpty() == true"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public q(Ljava/lang/String;)V
    .locals 3

    const-string v0, "url"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "ws:"

    const/4 v1, 0x1

    invoke-static {p1, v1, v0}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    const-string v2, "this as java.lang.String).substring(startIndex)"

    if-eqz v0, :cond_0

    const/4 v0, 0x3

    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "http:"

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const-string v0, "wss:"

    invoke-static {p1, v1, v0}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x4

    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "https:"

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_1
    :goto_0
    const-string v0, "<this>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lh3/n;

    invoke-direct {v0}, Lh3/n;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Lh3/n;->c(Lh3/o;Ljava/lang/String;)V

    invoke-virtual {v0}, Lh3/n;->a()Lh3/o;

    move-result-object p1

    iput-object p1, p0, LD0/p;->e:Ljava/lang/Object;

    return-void
.end method
