.class public final LA/b;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final f:LA/b;

.field public static final g:LA/b;

.field public static final h:LA/b;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LA/b;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LA/b;-><init>(II)V

    sput-object v0, LA/b;->f:LA/b;

    new-instance v0, LA/b;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LA/b;-><init>(II)V

    sput-object v0, LA/b;->g:LA/b;

    new-instance v0, LA/b;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LA/b;-><init>(II)V

    sput-object v0, LA/b;->h:LA/b;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, LA/b;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LA/b;->e:I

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
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
