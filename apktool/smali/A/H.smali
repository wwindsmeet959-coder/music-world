.class public final LA/H;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/view/View;

.field public final b:LA/A;

.field public c:LE2/m;

.field public d:LE2/m;

.field public e:Ly/b0;

.field public f:LC/X;

.field public g:Lv0/N0;

.field public h:LJ0/w;

.field public i:LJ0/m;

.field public final j:Ljava/util/ArrayList;

.field public final k:Ljava/lang/Object;

.field public l:Landroid/graphics/Rect;

.field public final m:LA/D;


# direct methods
.method public constructor <init>(Landroid/view/View;LA/e;LA/A;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA/H;->a:Landroid/view/View;

    iput-object p3, p0, LA/H;->b:LA/A;

    sget-object p1, LA/b;->g:LA/b;

    iput-object p1, p0, LA/H;->c:LE2/m;

    sget-object p1, LA/b;->h:LA/b;

    iput-object p1, p0, LA/H;->d:LE2/m;

    new-instance p1, LJ0/w;

    sget-wide v0, LD0/I;->b:J

    const/4 v2, 0x4

    const-string v3, ""

    invoke-direct {p1, v3, v2, v0, v1}, LJ0/w;-><init>(Ljava/lang/String;IJ)V

    iput-object p1, p0, LA/H;->h:LJ0/w;

    sget-object p1, LJ0/m;->g:LJ0/m;

    iput-object p1, p0, LA/H;->i:LJ0/m;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LA/H;->j:Ljava/util/ArrayList;

    sget-object p1, Lq2/g;->e:Lq2/g;

    new-instance v0, LA/z;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-static {p1, v0}, Lq2/a;->c(Lq2/g;LD2/a;)Lq2/f;

    move-result-object p1

    iput-object p1, p0, LA/H;->k:Ljava/lang/Object;

    new-instance p1, LA/D;

    invoke-direct {p1, p2, p3}, LA/D;-><init>(LA/e;LA/A;)V

    iput-object p1, p0, LA/H;->m:LA/D;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/inputmethod/EditorInfo;)LA/K;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    const/4 v3, 0x1

    iget-object v4, v0, LA/H;->h:LJ0/w;

    iget-object v5, v4, LJ0/w;->a:LD0/g;

    iget-object v5, v5, LD0/g;->a:Ljava/lang/String;

    iget-object v6, v0, LA/H;->i:LJ0/m;

    iget v7, v6, LJ0/m;->e:I

    invoke-static {v7, v3}, LJ0/l;->a(II)Z

    move-result v8

    const/4 v9, 0x4

    const/4 v10, 0x5

    const/4 v11, 0x7

    const/4 v12, 0x6

    const/4 v13, 0x3

    const/4 v14, 0x2

    iget-boolean v15, v6, LJ0/m;->a:Z

    if-eqz v8, :cond_1

    if-eqz v15, :cond_0

    :goto_0
    move v7, v12

    goto :goto_1

    :cond_0
    move v7, v2

    goto :goto_1

    :cond_1
    invoke-static {v7, v2}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_2

    move v7, v3

    goto :goto_1

    :cond_2
    invoke-static {v7, v14}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_3

    move v7, v14

    goto :goto_1

    :cond_3
    invoke-static {v7, v12}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_4

    move v7, v10

    goto :goto_1

    :cond_4
    invoke-static {v7, v10}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_5

    move v7, v11

    goto :goto_1

    :cond_5
    invoke-static {v7, v13}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_6

    move v7, v13

    goto :goto_1

    :cond_6
    invoke-static {v7, v9}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_7

    move v7, v9

    goto :goto_1

    :cond_7
    invoke-static {v7, v11}, LJ0/l;->a(II)Z

    move-result v7

    if-eqz v7, :cond_18

    goto :goto_0

    :goto_1
    iput v7, v1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    sget-object v7, LA/I;->a:LA/I;

    iget-object v8, v6, LJ0/m;->f:LK0/b;

    invoke-virtual {v7, v1, v8}, LA/I;->a(Landroid/view/inputmethod/EditorInfo;LK0/b;)V

    iget v7, v6, LJ0/m;->d:I

    invoke-static {v7, v3}, LJ0/o;->a(II)Z

    move-result v8

    const/16 v2, 0x8

    if-eqz v8, :cond_8

    :goto_2
    move v8, v3

    goto :goto_3

    :cond_8
    invoke-static {v7, v14}, LJ0/o;->a(II)Z

    move-result v8

    if-eqz v8, :cond_9

    iget v8, v1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    const/high16 v9, -0x80000000

    or-int/2addr v8, v9

    iput v8, v1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    goto :goto_2

    :cond_9
    invoke-static {v7, v13}, LJ0/o;->a(II)Z

    move-result v8

    if-eqz v8, :cond_a

    move v8, v14

    goto :goto_3

    :cond_a
    invoke-static {v7, v9}, LJ0/o;->a(II)Z

    move-result v8

    if-eqz v8, :cond_b

    move v8, v13

    goto :goto_3

    :cond_b
    invoke-static {v7, v10}, LJ0/o;->a(II)Z

    move-result v8

    if-eqz v8, :cond_c

    const/16 v8, 0x11

    goto :goto_3

    :cond_c
    invoke-static {v7, v12}, LJ0/o;->a(II)Z

    move-result v8

    if-eqz v8, :cond_d

    const/16 v8, 0x21

    goto :goto_3

    :cond_d
    invoke-static {v7, v11}, LJ0/o;->a(II)Z

    move-result v8

    if-eqz v8, :cond_e

    const/16 v8, 0x81

    goto :goto_3

    :cond_e
    invoke-static {v7, v2}, LJ0/o;->a(II)Z

    move-result v8

    if-eqz v8, :cond_f

    const/16 v8, 0x12

    goto :goto_3

    :cond_f
    const/16 v8, 0x9

    invoke-static {v7, v8}, LJ0/o;->a(II)Z

    move-result v8

    if-eqz v8, :cond_17

    const/16 v8, 0x2002

    :goto_3
    iput v8, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    if-nez v15, :cond_10

    and-int/lit8 v9, v8, 0x1

    if-ne v9, v3, :cond_10

    const/high16 v9, 0x20000

    or-int/2addr v8, v9

    iput v8, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    iget v8, v6, LJ0/m;->e:I

    invoke-static {v8, v3}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_10

    iget v8, v1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    const/high16 v9, 0x40000000    # 2.0f

    or-int/2addr v8, v9

    iput v8, v1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    :cond_10
    iget v8, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    and-int/2addr v8, v3

    if-ne v8, v3, :cond_14

    iget v8, v6, LJ0/m;->b:I

    invoke-static {v8, v3}, LJ0/n;->a(II)Z

    move-result v9

    if-eqz v9, :cond_11

    iget v8, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    or-int/lit16 v8, v8, 0x1000

    iput v8, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_4

    :cond_11
    invoke-static {v8, v14}, LJ0/n;->a(II)Z

    move-result v9

    if-eqz v9, :cond_12

    iget v8, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    or-int/lit16 v8, v8, 0x2000

    iput v8, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_4

    :cond_12
    invoke-static {v8, v13}, LJ0/n;->a(II)Z

    move-result v8

    if-eqz v8, :cond_13

    iget v8, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    or-int/lit16 v8, v8, 0x4000

    iput v8, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    :cond_13
    :goto_4
    iget-boolean v6, v6, LJ0/m;->c:Z

    if-eqz v6, :cond_14

    iget v6, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    const v8, 0x8000

    or-int/2addr v6, v8

    iput v6, v1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    :cond_14
    sget v6, LD0/I;->c:I

    iget-wide v8, v4, LJ0/w;->b:J

    const/16 v4, 0x20

    shr-long v12, v8, v4

    long-to-int v4, v12

    iput v4, v1, Landroid/view/inputmethod/EditorInfo;->initialSelStart:I

    const-wide v12, 0xffffffffL

    and-long/2addr v8, v12

    long-to-int v4, v8

    iput v4, v1, Landroid/view/inputmethod/EditorInfo;->initialSelEnd:I

    invoke-static {v1, v5}, Ld1/L;->r(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V

    iget v4, v1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    const/high16 v5, 0x2000000

    or-int/2addr v4, v5

    iput v4, v1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    sget-boolean v4, Lz/d;->a:Z

    if-eqz v4, :cond_15

    invoke-static {v7, v11}, LJ0/o;->a(II)Z

    move-result v4

    if-nez v4, :cond_15

    invoke-static {v7, v2}, LJ0/o;->a(II)Z

    move-result v2

    if-nez v2, :cond_15

    invoke-static {v1, v3}, Ld1/L;->s(Landroid/view/inputmethod/EditorInfo;Z)V

    sget-object v2, LA/s;->a:LA/s;

    invoke-virtual {v2, v1}, LA/s;->a(Landroid/view/inputmethod/EditorInfo;)V

    goto :goto_5

    :cond_15
    const/4 v2, 0x0

    invoke-static {v1, v2}, Ld1/L;->s(Landroid/view/inputmethod/EditorInfo;Z)V

    :goto_5
    sget-object v2, LA/F;->a:LA/E;

    invoke-static {}, Lm1/h;->c()Z

    move-result v2

    if-nez v2, :cond_16

    goto :goto_6

    :cond_16
    invoke-static {}, Lm1/h;->a()Lm1/h;

    move-result-object v2

    invoke-virtual {v2, v1}, Lm1/h;->f(Landroid/view/inputmethod/EditorInfo;)V

    :goto_6
    iget-object v4, v0, LA/H;->h:LJ0/w;

    iget-object v1, v0, LA/H;->i:LJ0/m;

    iget-boolean v6, v1, LJ0/m;->c:Z

    new-instance v5, LA/G;

    const/4 v1, 0x0

    invoke-direct {v5, v1, v0}, LA/G;-><init>(ILjava/lang/Object;)V

    iget-object v7, v0, LA/H;->e:Ly/b0;

    iget-object v8, v0, LA/H;->f:LC/X;

    iget-object v9, v0, LA/H;->g:Lv0/N0;

    new-instance v1, LA/K;

    move-object v3, v1

    invoke-direct/range {v3 .. v9}, LA/K;-><init>(LJ0/w;LA/G;ZLy/b0;LC/X;Lv0/N0;)V

    iget-object v2, v0, LA/H;->j:Ljava/util/ArrayList;

    new-instance v3, Ljava/lang/ref/WeakReference;

    invoke-direct {v3, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v1

    :cond_17
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Invalid Keyboard Type"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_18
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "invalid ImeAction"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method
