.class public final La0/i;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final f:La0/i;

.field public static final g:La0/i;

.field public static final h:La0/i;

.field public static final i:La0/i;

.field public static final j:La0/i;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, La0/i;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, La0/i;-><init>(II)V

    sput-object v0, La0/i;->f:La0/i;

    new-instance v0, La0/i;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, La0/i;-><init>(II)V

    sput-object v0, La0/i;->g:La0/i;

    new-instance v0, La0/i;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, La0/i;-><init>(II)V

    sput-object v0, La0/i;->h:La0/i;

    new-instance v0, La0/i;

    const/4 v1, 0x1

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, La0/i;-><init>(II)V

    sput-object v0, La0/i;->i:La0/i;

    new-instance v0, La0/i;

    const/4 v1, 0x1

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, La0/i;-><init>(II)V

    sput-object v0, La0/i;->j:La0/i;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, La0/i;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, La0/i;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, La0/t;

    invoke-static {p1}, La0/d;->B(La0/t;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, La0/t;

    invoke-static {p1}, La0/d;->B(La0/t;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, La0/b;

    iget p1, p1, La0/b;->a:I

    sget-object p1, La0/p;->b:La0/p;

    return-object p1

    :pswitch_2
    check-cast p1, La0/b;

    iget p1, p1, La0/b;->a:I

    sget-object p1, La0/p;->b:La0/p;

    return-object p1

    :pswitch_3
    check-cast p1, La0/k;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, La0/k;->b(Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
