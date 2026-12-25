.class public final Lp/b0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final f:Lp/b0;

.field public static final g:Lp/b0;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Lp/b0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lp/b0;-><init>(II)V

    sput-object v0, Lp/b0;->f:Lp/b0;

    new-instance v0, Lp/b0;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lp/b0;-><init>(II)V

    sput-object v0, Lp/b0;->g:Lp/b0;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Lp/b0;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lp/b0;->e:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lp/o0;

    invoke-direct {v0}, Lp/o0;-><init>()V

    return-object v0

    :pswitch_0
    sget-object v0, Lp/D;->a:Lp/D;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
