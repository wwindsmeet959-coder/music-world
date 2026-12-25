.class public final Ly/i;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final f:Ly/i;

.field public static final g:Ly/i;

.field public static final h:Ly/i;

.field public static final i:Ly/i;

.field public static final j:Ly/i;

.field public static final k:Ly/i;

.field public static final l:Ly/i;

.field public static final m:Ly/i;

.field public static final n:Ly/i;

.field public static final o:Ly/i;

.field public static final p:Ly/i;

.field public static final q:Ly/i;

.field public static final r:Ly/i;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->f:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->g:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->h:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->i:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->j:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->k:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->l:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->m:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->n:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/16 v2, 0x9

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->o:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/16 v2, 0xa

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->p:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/16 v2, 0xb

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->q:Ly/i;

    new-instance v0, Ly/i;

    const/4 v1, 0x1

    const/16 v2, 0xc

    invoke-direct {v0, v1, v2}, Ly/i;-><init>(II)V

    sput-object v0, Ly/i;->r:Ly/i;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Ly/i;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    const/4 v0, 0x0

    const-wide v1, 0xffffffffL

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x0

    iget v5, p0, Ly/i;->e:I

    packed-switch v5, :pswitch_data_0

    check-cast p1, LB0/i;

    sget-object v0, LB0/s;->a:[LL2/e;

    sget-object v0, LB0/q;->m:LB0/t;

    invoke-virtual {p1, v0, v3}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    return-object v3

    :pswitch_0
    check-cast p1, Ljava/util/List;

    new-instance v0, Ly/B0;

    const/4 v1, 0x1

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type kotlin.Boolean"

    invoke-static {v2, v1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lr/T;->d:Lr/T;

    goto :goto_0

    :cond_0
    sget-object v1, Lr/T;->e:Lr/T;

    :goto_0
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    const-string v2, "null cannot be cast to non-null type kotlin.Float"

    invoke-static {v2, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-direct {v0, v1, p1}, Ly/B0;-><init>(Lr/T;F)V

    return-object v0

    :pswitch_1
    check-cast p1, LC/T;

    invoke-virtual {p1}, LC/T;->b()Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v0

    new-instance v3, LJ0/g;

    iget-wide v5, p1, LC/T;->f:J

    sget p1, LD0/I;->c:I

    and-long/2addr v1, v5

    long-to-int p1, v1

    sub-int/2addr v0, p1

    invoke-direct {v3, v4, v0}, LJ0/g;-><init>(II)V

    move-object v0, v3

    :cond_1
    return-object v0

    :pswitch_2
    check-cast p1, LC/T;

    invoke-virtual {p1}, LC/T;->c()Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v0

    new-instance v3, LJ0/g;

    iget-wide v5, p1, LC/T;->f:J

    sget p1, LD0/I;->c:I

    and-long/2addr v1, v5

    long-to-int p1, v1

    sub-int/2addr p1, v0

    invoke-direct {v3, p1, v4}, LJ0/g;-><init>(II)V

    move-object v0, v3

    :cond_2
    return-object v0

    :pswitch_3
    check-cast p1, LC/T;

    invoke-virtual {p1}, LC/T;->d()Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v0

    new-instance v3, LJ0/g;

    iget-wide v5, p1, LC/T;->f:J

    sget p1, LD0/I;->c:I

    and-long/2addr v1, v5

    long-to-int p1, v1

    sub-int/2addr v0, p1

    invoke-direct {v3, v4, v0}, LJ0/g;-><init>(II)V

    move-object v0, v3

    :cond_3
    return-object v0

    :pswitch_4
    check-cast p1, LC/T;

    invoke-virtual {p1}, LC/T;->e()Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v0

    new-instance v3, LJ0/g;

    iget-wide v5, p1, LC/T;->f:J

    sget p1, LD0/I;->c:I

    and-long/2addr v1, v5

    long-to-int p1, v1

    sub-int/2addr p1, v0

    invoke-direct {v3, p1, v4}, LJ0/g;-><init>(II)V

    move-object v0, v3

    :cond_4
    return-object v0

    :pswitch_5
    check-cast p1, LC/T;

    iget-object v3, p1, LC/T;->g:LD0/g;

    iget-object v3, v3, LD0/g;->a:Ljava/lang/String;

    iget-wide v5, p1, LC/T;->f:J

    sget v7, LD0/I;->c:I

    and-long/2addr v5, v1

    long-to-int v5, v5

    invoke-static {v5, v3}, Ly/X;->p(ILjava/lang/String;)I

    move-result v3

    const/4 v5, -0x1

    if-eq v3, v5, :cond_5

    new-instance v0, LJ0/g;

    iget-wide v5, p1, LC/T;->f:J

    and-long/2addr v1, v5

    long-to-int p1, v1

    sub-int/2addr v3, p1

    invoke-direct {v0, v4, v3}, LJ0/g;-><init>(II)V

    :cond_5
    return-object v0

    :pswitch_6
    check-cast p1, LC/T;

    new-instance v0, LJ0/g;

    iget-wide v5, p1, LC/T;->f:J

    sget v3, LD0/I;->c:I

    and-long v7, v5, v1

    long-to-int v3, v7

    iget-object p1, p1, LC/T;->g:LD0/g;

    iget-object p1, p1, LD0/g;->a:Ljava/lang/String;

    and-long/2addr v1, v5

    long-to-int v1, v1

    invoke-static {v1, p1}, Ly/X;->s(ILjava/lang/String;)I

    move-result p1

    sub-int/2addr v3, p1

    invoke-direct {v0, v3, v4}, LJ0/g;-><init>(II)V

    return-object v0

    :pswitch_7
    check-cast p1, Lo/L;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {p1, v1, v4}, Lo/L;->a(Ljava/lang/Float;I)V

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const/16 v1, 0x1f3

    invoke-virtual {p1, v0, v1}, Lo/L;->a(Ljava/lang/Float;I)V

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    const/16 v2, 0x1f4

    invoke-virtual {p1, v1, v2}, Lo/L;->a(Ljava/lang/Float;I)V

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const/16 v1, 0x3e7

    invoke-virtual {p1, v0, v1}, Lo/L;->a(Ljava/lang/Float;I)V

    return-object v3

    :pswitch_8
    check-cast p1, LJ0/w;

    return-object v3

    :pswitch_9
    check-cast p1, Ls0/P;

    return-object v3

    :pswitch_a
    check-cast p1, Ls0/P;

    return-object v3

    :pswitch_b
    check-cast p1, LD0/G;

    return-object v3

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
