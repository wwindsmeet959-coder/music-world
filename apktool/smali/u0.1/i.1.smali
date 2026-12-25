.class public final Lu0/i;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final f:Lu0/i;

.field public static final g:Lu0/i;

.field public static final h:Lu0/i;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Lu0/i;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lu0/i;-><init>(II)V

    sput-object v0, Lu0/i;->f:Lu0/i;

    new-instance v0, Lu0/i;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lu0/i;-><init>(II)V

    sput-object v0, Lu0/i;->g:Lu0/i;

    new-instance v0, Lu0/i;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lu0/i;-><init>(II)V

    sput-object v0, Lu0/i;->h:Lu0/i;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Lu0/i;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lu0/i;->e:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lu0/D;

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1, v2}, Lu0/D;-><init>(ZII)V

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    return-object v0

    :pswitch_1
    new-instance v0, Lu0/D;

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v3, v1, v2}, Lu0/D;-><init>(ZII)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
