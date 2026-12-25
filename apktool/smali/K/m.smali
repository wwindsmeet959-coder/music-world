.class public final LK/m;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final d:LK/m;

.field public static final e:LK/m;

.field public static final f:LK/m;

.field public static final g:LK/m;


# instance fields
.field public final synthetic c:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LK/m;

    const/4 v1, 0x1

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, LK/m;-><init>(III)V

    sput-object v0, LK/m;->d:LK/m;

    new-instance v0, LK/m;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v1, v2}, LK/m;-><init>(III)V

    sput-object v0, LK/m;->e:LK/m;

    new-instance v0, LK/m;

    const/4 v1, 0x1

    const/4 v2, 0x2

    const/4 v3, 0x2

    invoke-direct {v0, v1, v2, v3}, LK/m;-><init>(III)V

    sput-object v0, LK/m;->f:LK/m;

    new-instance v0, LK/m;

    const/4 v1, 0x1

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LK/m;-><init>(III)V

    sput-object v0, LK/m;->g:LK/m;

    return-void
.end method

.method public synthetic constructor <init>(III)V
    .locals 0

    iput p3, p0, LK/m;->c:I

    invoke-direct {p0, p1, p2}, LK/C;-><init>(II)V

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 4

    iget v0, p0, LK/m;->c:I

    packed-switch v0, :pswitch_data_0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, p2}, LC/o;->d(I)I

    move-result p1

    instance-of p2, v0, LJ/B0;

    if-eqz p2, :cond_0

    move-object p2, v0

    check-cast p2, LJ/B0;

    iget-object p2, p2, LJ/B0;->a:LJ/A0;

    iget-object v1, p4, LJ/t;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    iget p2, p3, LJ/H0;->t:I

    invoke-virtual {p3, p2, p1}, LJ/H0;->F(II)I

    move-result p2

    invoke-virtual {p3, p2}, LJ/H0;->g(I)I

    move-result p2

    iget-object v1, p3, LJ/H0;->c:[Ljava/lang/Object;

    aget-object v2, v1, p2

    aput-object v0, v1, p2

    instance-of p2, v2, LJ/B0;

    if-eqz p2, :cond_1

    invoke-virtual {p3}, LJ/H0;->o()I

    move-result p2

    iget v0, p3, LJ/H0;->t:I

    invoke-virtual {p3, v0, p1}, LJ/H0;->F(II)I

    move-result p1

    sub-int/2addr p2, p1

    check-cast v2, LJ/B0;

    iget-object p1, v2, LJ/B0;->a:LJ/A0;

    const/4 p3, -0x1

    invoke-virtual {p4, p2, p3, p3, p1}, LJ/t;->h(IIILjava/lang/Object;)V

    goto :goto_0

    :cond_1
    instance-of p1, v2, LJ/s0;

    if-eqz p1, :cond_2

    check-cast v2, LJ/s0;

    invoke-virtual {v2}, LJ/s0;->d()V

    :cond_2
    :goto_0
    return-void

    :pswitch_0
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v1}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJ/c;

    invoke-virtual {p1, p2}, LC/o;->d(I)I

    move-result p1

    instance-of p2, v0, LJ/B0;

    if-eqz p2, :cond_3

    move-object p2, v0

    check-cast p2, LJ/B0;

    iget-object p2, p2, LJ/B0;->a:LJ/A0;

    iget-object v2, p4, LJ/t;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    invoke-virtual {p3, v1}, LJ/H0;->c(LJ/c;)I

    move-result p2

    invoke-virtual {p3, p2, p1}, LJ/H0;->F(II)I

    move-result v1

    invoke-virtual {p3, v1}, LJ/H0;->g(I)I

    move-result v1

    iget-object v2, p3, LJ/H0;->c:[Ljava/lang/Object;

    aget-object v3, v2, v1

    aput-object v0, v2, v1

    instance-of v0, v3, LJ/B0;

    if-eqz v0, :cond_5

    invoke-virtual {p3}, LJ/H0;->o()I

    move-result v0

    invoke-virtual {p3, p2, p1}, LJ/H0;->F(II)I

    move-result p1

    sub-int/2addr v0, p1

    check-cast v3, LJ/B0;

    iget-object p1, v3, LJ/B0;->b:LJ/c;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, LJ/c;->a()Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-virtual {p3, p1}, LJ/H0;->c(LJ/c;)I

    move-result p1

    invoke-virtual {p3}, LJ/H0;->o()I

    move-result p2

    iget-object v1, p3, LJ/H0;->b:[I

    invoke-virtual {p3, p1}, LJ/H0;->q(I)I

    move-result v2

    add-int/2addr v2, p1

    invoke-virtual {p3, v2}, LJ/H0;->p(I)I

    move-result v2

    invoke-virtual {p3, v1, v2}, LJ/H0;->f([II)I

    move-result p3

    sub-int/2addr p2, p3

    goto :goto_1

    :cond_4
    const/4 p1, -0x1

    move p2, p1

    :goto_1
    iget-object p3, v3, LJ/B0;->a:LJ/A0;

    invoke-virtual {p4, v0, p1, p2, p3}, LJ/t;->h(IIILjava/lang/Object;)V

    goto :goto_2

    :cond_5
    instance-of p1, v3, LJ/s0;

    if-eqz p1, :cond_6

    check-cast v3, LJ/s0;

    invoke-virtual {v3}, LJ/s0;->d()V

    :cond_6
    :goto_2
    return-void

    :pswitch_1
    const/4 p4, 0x0

    invoke-virtual {p1, p4}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ/c;

    invoke-virtual {p1, p4}, LC/o;->d(I)I

    move-result p1

    invoke-virtual {p2}, LI0/h;->B()V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p3, v0}, LJ/H0;->c(LJ/c;)I

    move-result p4

    invoke-virtual {p3, p4}, LJ/H0;->w(I)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p3, Lu0/D;

    iget-object p2, p2, LI0/h;->g:Ljava/lang/Object;

    check-cast p2, Lu0/D;

    invoke-virtual {p2, p1, p3}, Lu0/D;->x(ILu0/D;)V

    return-void

    :pswitch_2
    const/4 p4, 0x0

    invoke-virtual {p1, p4}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v1}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJ/c;

    invoke-virtual {p1, p4}, LC/o;->d(I)I

    const-string p1, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"

    invoke-static {p1, p2}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p3, v1}, LJ/H0;->c(LJ/c;)I

    move-result p1

    invoke-virtual {p3, p1, v0}, LJ/H0;->M(ILjava/lang/Object;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object p1, v0

    check-cast p1, Lu0/D;

    invoke-virtual {p2, v0}, LI0/h;->h(Ljava/lang/Object;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(I)Ljava/lang/String;
    .locals 1

    iget v0, p0, LK/m;->c:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    invoke-static {p1, v0}, La/a;->g0(II)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "groupSlotIndex"

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, LK/C;->b(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1

    :pswitch_0
    const/4 v0, 0x0

    invoke-static {p1, v0}, La/a;->g0(II)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p1, "groupSlotIndex"

    goto :goto_1

    :cond_1
    invoke-super {p0, p1}, LK/C;->b(I)Ljava/lang/String;

    move-result-object p1

    :goto_1
    return-object p1

    :pswitch_1
    const/4 v0, 0x0

    invoke-static {p1, v0}, La/a;->g0(II)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string p1, "insertIndex"

    goto :goto_2

    :cond_2
    invoke-super {p0, p1}, LK/C;->b(I)Ljava/lang/String;

    move-result-object p1

    :goto_2
    return-object p1

    :pswitch_2
    const/4 v0, 0x0

    invoke-static {p1, v0}, La/a;->g0(II)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string p1, "insertIndex"

    goto :goto_3

    :cond_3
    invoke-super {p0, p1}, LK/C;->b(I)Ljava/lang/String;

    move-result-object p1

    :goto_3
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(I)Ljava/lang/String;
    .locals 1

    iget v0, p0, LK/m;->c:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "value"

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, LK/C;->c(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1

    :pswitch_0
    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p1, "value"

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string p1, "anchor"

    goto :goto_1

    :cond_2
    invoke-super {p0, p1}, LK/C;->c(I)Ljava/lang/String;

    move-result-object p1

    :goto_1
    return-object p1

    :pswitch_1
    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string p1, "groupAnchor"

    goto :goto_2

    :cond_3
    invoke-super {p0, p1}, LK/C;->c(I)Ljava/lang/String;

    move-result-object p1

    :goto_2
    return-object p1

    :pswitch_2
    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_4

    const-string p1, "factory"

    goto :goto_3

    :cond_4
    const/4 v0, 0x1

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string p1, "groupAnchor"

    goto :goto_3

    :cond_5
    invoke-super {p0, p1}, LK/C;->c(I)Ljava/lang/String;

    move-result-object p1

    :goto_3
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
