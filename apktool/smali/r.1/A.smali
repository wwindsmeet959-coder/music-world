.class public final Lr/A;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final f:Lr/A;

.field public static final g:Lr/A;

.field public static final h:Lr/A;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Lr/A;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lr/A;-><init>(II)V

    sput-object v0, Lr/A;->f:Lr/A;

    new-instance v0, Lr/A;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lr/A;-><init>(II)V

    sput-object v0, Lr/A;->g:Lr/A;

    new-instance v0, Lr/A;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lr/A;-><init>(II)V

    sput-object v0, Lr/A;->h:Lr/A;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Lr/A;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lr/A;->e:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
