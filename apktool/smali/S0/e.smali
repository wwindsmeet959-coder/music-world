.class public final LS0/e;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final f:LS0/e;

.field public static final g:LS0/e;

.field public static final h:LS0/e;

.field public static final i:LS0/e;

.field public static final j:LS0/e;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LS0/e;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LS0/e;-><init>(II)V

    sput-object v0, LS0/e;->f:LS0/e;

    new-instance v0, LS0/e;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LS0/e;-><init>(II)V

    sput-object v0, LS0/e;->g:LS0/e;

    new-instance v0, LS0/e;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LS0/e;-><init>(II)V

    sput-object v0, LS0/e;->h:LS0/e;

    new-instance v0, LS0/e;

    const/4 v1, 0x1

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, LS0/e;-><init>(II)V

    sput-object v0, LS0/e;->i:LS0/e;

    new-instance v0, LS0/e;

    const/4 v1, 0x1

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LS0/e;-><init>(II)V

    sput-object v0, LS0/e;->j:LS0/e;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, LS0/e;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget v1, p0, LS0/e;->e:I

    packed-switch v1, :pswitch_data_0

    check-cast p1, LS0/t;

    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, LS0/t;->l()V

    :cond_0
    return-object v0

    :pswitch_0
    check-cast p1, Ls0/P;

    return-object v0

    :pswitch_1
    check-cast p1, LB0/i;

    sget-object v1, LB0/s;->a:[LL2/e;

    sget-object v1, LB0/q;->q:LB0/t;

    invoke-virtual {p1, v1, v0}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    return-object v0

    :pswitch_2
    check-cast p1, Ls0/P;

    return-object v0

    :pswitch_3
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
