.class public final Lu0/e;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final f:Lu0/e;

.field public static final g:Lu0/e;

.field public static final h:Lu0/e;

.field public static final i:Lu0/e;

.field public static final j:Lu0/e;

.field public static final k:Lu0/e;

.field public static final l:Lu0/e;

.field public static final m:Lu0/e;

.field public static final n:Lu0/e;

.field public static final o:Lu0/e;

.field public static final p:Lu0/e;

.field public static final q:Lu0/e;

.field public static final r:Lu0/e;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->f:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->g:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->h:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->i:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->j:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->k:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->l:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->m:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->n:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/16 v2, 0x9

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->o:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/16 v2, 0xa

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->p:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/16 v2, 0xb

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->q:Lu0/e;

    new-instance v0, Lu0/e;

    const/4 v1, 0x1

    const/16 v2, 0xc

    invoke-direct {v0, v1, v2}, Lu0/e;-><init>(II)V

    sput-object v0, Lu0/e;->r:Lu0/e;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Lu0/e;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lu0/e;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lu0/D;

    invoke-virtual {p1}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lu0/D;->B()V

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lu0/D;

    invoke-virtual {p1}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    const/4 v1, 0x7

    invoke-static {p1, v0, v1}, Lu0/D;->R(Lu0/D;ZI)V

    :cond_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Lu0/D;

    invoke-virtual {p1}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    const/4 v1, 0x7

    invoke-static {p1, v0, v1}, Lu0/D;->P(Lu0/D;ZI)V

    :cond_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Lu0/D;

    invoke-virtual {p1}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lu0/D;->O(Z)V

    :cond_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, Lu0/D;

    invoke-virtual {p1}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lu0/D;->O(Z)V

    :cond_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, Lu0/D;

    invoke-virtual {p1}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_5

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lu0/D;->Q(Z)V

    :cond_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    check-cast p1, Lu0/D;

    invoke-virtual {p1}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lu0/D;->Q(Z)V

    :cond_6
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_6
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Lu0/g0;

    invoke-interface {p1}, Lu0/g0;->F()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_7
    check-cast p1, Lu0/c0;

    invoke-virtual {p1}, Lu0/c0;->F()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object p1, p1, Lu0/c0;->d:Lu0/b0;

    invoke-interface {p1}, Lu0/b0;->M()V

    :cond_7
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_8
    check-cast p1, Lu0/Z;

    invoke-virtual {p1}, Lu0/Z;->F()Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, p1, Lu0/Z;->C:Lu0/u;

    const/4 v1, 0x1

    if-nez v0, :cond_8

    invoke-virtual {p1, v1}, Lu0/Z;->r1(Z)V

    goto/16 :goto_0

    :cond_8
    sget-object v2, Lu0/Z;->I:Lu0/u;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v0, Lu0/u;->a:F

    iput v3, v2, Lu0/u;->a:F

    iget v3, v0, Lu0/u;->b:F

    iput v3, v2, Lu0/u;->b:F

    iget v3, v0, Lu0/u;->c:F

    iput v3, v2, Lu0/u;->c:F

    iget v3, v0, Lu0/u;->d:F

    iput v3, v2, Lu0/u;->d:F

    iget v3, v0, Lu0/u;->e:F

    iput v3, v2, Lu0/u;->e:F

    iget v3, v0, Lu0/u;->f:F

    iput v3, v2, Lu0/u;->f:F

    iget v3, v0, Lu0/u;->g:F

    iput v3, v2, Lu0/u;->g:F

    iget v3, v0, Lu0/u;->h:F

    iput v3, v2, Lu0/u;->h:F

    iget-wide v3, v0, Lu0/u;->i:J

    iput-wide v3, v2, Lu0/u;->i:J

    invoke-virtual {p1, v1}, Lu0/Z;->r1(Z)V

    iget v3, v2, Lu0/u;->a:F

    iget v4, v0, Lu0/u;->a:F

    cmpg-float v3, v3, v4

    if-nez v3, :cond_9

    iget v3, v2, Lu0/u;->b:F

    iget v4, v0, Lu0/u;->b:F

    cmpg-float v3, v3, v4

    if-nez v3, :cond_9

    iget v3, v2, Lu0/u;->c:F

    iget v4, v0, Lu0/u;->c:F

    cmpg-float v3, v3, v4

    if-nez v3, :cond_9

    iget v3, v2, Lu0/u;->d:F

    iget v4, v0, Lu0/u;->d:F

    cmpg-float v3, v3, v4

    if-nez v3, :cond_9

    iget v3, v2, Lu0/u;->e:F

    iget v4, v0, Lu0/u;->e:F

    cmpg-float v3, v3, v4

    if-nez v3, :cond_9

    iget v3, v2, Lu0/u;->f:F

    iget v4, v0, Lu0/u;->f:F

    cmpg-float v3, v3, v4

    if-nez v3, :cond_9

    iget v3, v2, Lu0/u;->g:F

    iget v4, v0, Lu0/u;->g:F

    cmpg-float v3, v3, v4

    if-nez v3, :cond_9

    iget v3, v2, Lu0/u;->h:F

    iget v4, v0, Lu0/u;->h:F

    cmpg-float v3, v3, v4

    if-nez v3, :cond_9

    iget-wide v2, v2, Lu0/u;->i:J

    iget-wide v4, v0, Lu0/u;->i:J

    cmp-long v0, v2, v4

    if-nez v0, :cond_9

    goto :goto_0

    :cond_9
    iget-object p1, p1, Lu0/Z;->o:Lu0/D;

    iget-object v0, p1, Lu0/D;->z:Lu0/K;

    iget v2, v0, Lu0/K;->n:I

    if-lez v2, :cond_c

    iget-boolean v2, v0, Lu0/K;->m:Z

    if-nez v2, :cond_a

    iget-boolean v2, v0, Lu0/K;->l:Z

    if-eqz v2, :cond_b

    :cond_a
    const/4 v2, 0x0

    invoke-virtual {p1, v2}, Lu0/D;->Q(Z)V

    :cond_b
    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    invoke-virtual {v0}, Lu0/J;->A0()V

    :cond_c
    iget-object v0, p1, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_d

    iget-object v2, v0, Lv0/t;->J:Lu0/Q;

    iget-object v2, v2, Lu0/Q;->e:LA/A;

    iget-object v2, v2, LA/A;->e:Ljava/lang/Object;

    check-cast v2, LL/d;

    invoke-virtual {v2, p1}, LL/d;->c(Ljava/lang/Object;)V

    iput-boolean v1, p1, Lu0/D;->F:Z

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lv0/t;->E(Lu0/D;)V

    :cond_d
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_9
    check-cast p1, Lu0/Z;

    iget-object p1, p1, Lu0/Z;->G:Lu0/e0;

    if-eqz p1, :cond_e

    invoke-interface {p1}, Lu0/e0;->invalidate()V

    :cond_e
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_a
    check-cast p1, Lu0/j0;

    invoke-virtual {p1}, Lu0/j0;->F()Z

    move-result v0

    if-eqz v0, :cond_f

    iget-object v0, p1, Lu0/j0;->e:Lu0/N;

    invoke-virtual {v0, p1}, Lu0/N;->y0(Lu0/j0;)V

    :cond_f
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_b
    check-cast p1, Lu0/c;

    invoke-virtual {p1}, Lu0/c;->K0()V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
