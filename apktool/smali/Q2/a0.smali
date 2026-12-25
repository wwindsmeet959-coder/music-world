.class public final synthetic LQ2/a0;
.super LE2/j;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V
    .locals 7

    iput p7, p0, LQ2/a0;->l:I

    move-object v0, p0

    move v1, p1

    move v2, p6

    move-object v3, p3

    move-object v4, p2

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, LE2/j;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LQ2/a0;->l:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lm0/c;

    iget-object p1, p1, Lm0/c;->a:Landroid/view/KeyEvent;

    iget-object v0, p0, LE2/d;->e:Ljava/lang/Object;

    check-cast v0, Ly/r0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v1, :cond_4

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getUnicodeChar()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Character;->isISOControl(I)Z

    move-result v1

    if-nez v1, :cond_4

    iget-object v1, v0, Ly/r0;->i:Ly/N;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getUnicodeChar()I

    move-result v4

    const/high16 v5, -0x80000000

    and-int/2addr v5, v4

    if-eqz v5, :cond_0

    const v5, 0x7fffffff

    and-int/2addr v4, v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v1, Ly/N;->a:Ljava/lang/Integer;

    move-object v5, v2

    goto :goto_0

    :cond_0
    iget-object v5, v1, Ly/N;->a:Ljava/lang/Integer;

    if-eqz v5, :cond_2

    iput-object v2, v1, Ly/N;->a:Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v1, v4}, Landroid/view/KeyCharacterMap;->getDeadChar(II)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    if-nez v1, :cond_1

    move-object v5, v2

    :cond_1
    if-nez v5, :cond_3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    goto :goto_0

    :cond_2
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    :cond_3
    :goto_0
    if-eqz v5, :cond_4

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->appendCodePoint(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v4, LJ0/a;

    invoke-direct {v4, v1, v3}, LJ0/a;-><init>(Ljava/lang/String;I)V

    goto :goto_1

    :cond_4
    move-object v4, v2

    :goto_1
    iget-object v1, v0, Ly/r0;->f:LC/g0;

    iget-boolean v5, v0, Ly/r0;->d:Z

    const/4 v6, 0x0

    if-eqz v4, :cond_6

    if-eqz v5, :cond_5

    invoke-static {v4}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {v0, p1}, Ly/r0;->a(Ljava/util/List;)V

    iput-object v2, v1, LC/g0;->a:Ljava/lang/Float;

    goto :goto_2

    :cond_5
    move v3, v6

    :goto_2
    move v6, v3

    goto :goto_3

    :cond_6
    invoke-static {p1}, Lm0/d;->X(Landroid/view/KeyEvent;)I

    move-result v2

    const/4 v4, 0x2

    invoke-static {v2, v4}, Lf/b;->f(II)Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_3

    :cond_7
    iget-object v2, v0, Ly/r0;->j:Ly/T;

    invoke-interface {v2, p1}, Ly/T;->i(Landroid/view/KeyEvent;)I

    move-result p1

    if-eqz p1, :cond_c

    const/4 v2, 0x1

    const/4 v4, 0x0

    packed-switch p1, :pswitch_data_1

    const/4 p1, 0x0

    throw p1

    :pswitch_0
    move v2, v4

    :pswitch_1
    if-eqz v2, :cond_8

    if-nez v5, :cond_8

    goto :goto_3

    :cond_8
    new-instance v2, LE2/s;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-boolean v3, v2, LE2/s;->d:Z

    new-instance v4, LJ/r0;

    invoke-direct {v4, p1, v0, v2}, LJ/r0;-><init>(ILy/r0;LE2/s;)V

    new-instance p1, LC/T;

    iget-object v5, v0, Ly/r0;->a:Ly/b0;

    invoke-virtual {v5}, Ly/b0;->d()Ly/D0;

    move-result-object v5

    iget-object v6, v0, Ly/r0;->c:LJ0/w;

    iget-object v7, v0, Ly/r0;->g:Ly/J0;

    invoke-direct {p1, v6, v7, v5, v1}, LC/T;-><init>(LJ0/w;Ly/J0;Ly/D0;LC/g0;)V

    invoke-virtual {v4, p1}, LJ/r0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v4, p1, LC/T;->f:J

    iget-wide v7, v6, LJ0/w;->b:J

    invoke-static {v4, v5, v7, v8}, LD0/I;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_9

    iget-object v1, p1, LC/T;->g:LD0/g;

    iget-object v4, v6, LJ0/w;->a:LD0/g;

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    :cond_9
    iget-wide v4, p1, LC/T;->f:J

    iget-object p1, p1, LC/T;->g:LD0/g;

    const/4 v1, 0x4

    invoke-static {v6, p1, v4, v5, v1}, LJ0/w;->a(LJ0/w;LD0/g;JI)LJ0/w;

    move-result-object p1

    iget-object v1, v0, Ly/r0;->k:LD2/c;

    invoke-interface {v1, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    iget-object p1, v0, Ly/r0;->h:Ly/I0;

    if-eqz p1, :cond_b

    iput-boolean v3, p1, Ly/I0;->f:Z

    :cond_b
    iget-boolean v6, v2, LE2/s;->d:Z

    :cond_c
    :goto_3
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, La0/b;

    iget p1, p1, La0/b;->a:I

    iget-object v0, p0, LE2/d;->e:Ljava/lang/Object;

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x7

    invoke-static {p1, v1}, La0/b;->a(II)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_11

    const/16 v1, 0x8

    invoke-static {p1, v1}, La0/b;->a(II)Z

    move-result v1

    if-eqz v1, :cond_d

    goto :goto_6

    :cond_d
    invoke-static {p1}, La0/d;->J(I)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_10

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-virtual {v0}, Lv0/t;->x()Lb0/d;

    move-result-object v1

    if-eqz v1, :cond_e

    invoke-static {v1}, Lc0/p;->C(Lb0/d;)Landroid/graphics/Rect;

    move-result-object v1

    goto :goto_4

    :cond_e
    const/4 v1, 0x0

    :goto_4
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    move-result-object v3

    if-nez v1, :cond_f

    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v3, v0, v4, p1}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    goto :goto_5

    :cond_f
    invoke-virtual {v3, v0, v1, p1}, Landroid/view/FocusFinder;->findNextFocusFromRect(Landroid/view/ViewGroup;Landroid/graphics/Rect;I)Landroid/view/View;

    move-result-object v0

    :goto_5
    if-eqz v0, :cond_11

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1, v1}, La0/d;->E(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z

    move-result v2

    goto :goto_6

    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Invalid focus direction"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_11
    :goto_6
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_3
    check-cast p1, LD2/a;

    iget-object v0, p0, LE2/d;->e:Ljava/lang/Object;

    check-cast v0, Lv0/t;

    iget-object v0, v0, Lv0/t;->s0:LL/d;

    invoke-virtual {v0, p1}, LL/d;->i(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    invoke-virtual {v0, p1}, LL/d;->c(Ljava/lang/Object;)V

    :cond_12
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    iget-object v0, p0, LE2/d;->e:Ljava/lang/Object;

    check-cast v0, LQ2/b0;

    invoke-virtual {v0, p1}, LQ2/b0;->k(Ljava/lang/Throwable;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method
