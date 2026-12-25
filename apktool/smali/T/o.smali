.class public final LT/o;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final f:LT/o;

.field public static final g:LT/o;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LT/o;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LT/o;-><init>(II)V

    sput-object v0, LT/o;->f:LT/o;

    new-instance v0, LT/o;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LT/o;-><init>(II)V

    sput-object v0, LT/o;->g:LT/o;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, LT/o;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LT/o;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LT/n;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LT/n;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
