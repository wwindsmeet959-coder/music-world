.class public final LJ0/d;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final f:LJ0/d;

.field public static final g:LJ0/d;

.field public static final h:LJ0/d;

.field public static final i:LJ0/d;

.field public static final j:LJ0/d;

.field public static final k:LJ0/d;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LJ0/d;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LJ0/d;-><init>(II)V

    sput-object v0, LJ0/d;->f:LJ0/d;

    new-instance v0, LJ0/d;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LJ0/d;-><init>(II)V

    sput-object v0, LJ0/d;->g:LJ0/d;

    new-instance v0, LJ0/d;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LJ0/d;-><init>(II)V

    sput-object v0, LJ0/d;->h:LJ0/d;

    new-instance v0, LJ0/d;

    const/4 v1, 0x1

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, LJ0/d;-><init>(II)V

    sput-object v0, LJ0/d;->i:LJ0/d;

    new-instance v0, LJ0/d;

    const/4 v1, 0x1

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LJ0/d;-><init>(II)V

    sput-object v0, LJ0/d;->j:LJ0/d;

    new-instance v0, LJ0/d;

    const/4 v1, 0x1

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, LJ0/d;-><init>(II)V

    sput-object v0, LJ0/d;->k:LJ0/d;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, LJ0/d;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LJ0/d;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ0/l;

    iget p1, p1, LJ0/l;->a:I

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/util/List;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, LJ0/l;

    iget p1, p1, LJ0/l;->a:I

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Ljava/util/List;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, Lc0/D;

    iget-object p1, p1, Lc0/D;->a:[F

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, Lc0/D;

    iget-object p1, p1, Lc0/D;->a:[F

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
