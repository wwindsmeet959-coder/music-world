.class public final LG/G;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final f:LG/G;

.field public static final g:LG/G;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LG/G;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LG/G;-><init>(II)V

    sput-object v0, LG/G;->f:LG/G;

    new-instance v0, LG/G;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LG/G;-><init>(II)V

    sput-object v0, LG/G;->g:LG/G;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, LG/G;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget v1, p0, LG/G;->e:I

    packed-switch v1, :pswitch_data_0

    check-cast p1, LD0/G;

    return-object v0

    :pswitch_0
    check-cast p1, LB0/i;

    sget-object v1, LB0/s;->a:[LL2/e;

    sget-object v1, LB0/q;->l:LB0/t;

    sget-object v2, LB0/s;->a:[LL2/e;

    const/4 v3, 0x5

    aget-object v2, v2, v3

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, p1, v2}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
