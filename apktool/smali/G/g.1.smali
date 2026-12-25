.class public final LG/g;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final f:LG/g;

.field public static final g:LG/g;

.field public static final h:LG/g;

.field public static final i:LG/g;

.field public static final j:LG/g;

.field public static final k:LG/g;

.field public static final l:LG/g;

.field public static final m:LG/g;

.field public static final n:LG/g;

.field public static final o:LG/g;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LG/g;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LG/g;-><init>(II)V

    sput-object v0, LG/g;->f:LG/g;

    new-instance v0, LG/g;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LG/g;-><init>(II)V

    sput-object v0, LG/g;->g:LG/g;

    new-instance v0, LG/g;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LG/g;-><init>(II)V

    sput-object v0, LG/g;->h:LG/g;

    new-instance v0, LG/g;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, LG/g;-><init>(II)V

    sput-object v0, LG/g;->i:LG/g;

    new-instance v0, LG/g;

    const/4 v1, 0x0

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LG/g;-><init>(II)V

    sput-object v0, LG/g;->j:LG/g;

    new-instance v0, LG/g;

    const/4 v1, 0x0

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, LG/g;-><init>(II)V

    sput-object v0, LG/g;->k:LG/g;

    new-instance v0, LG/g;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, LG/g;-><init>(II)V

    sput-object v0, LG/g;->l:LG/g;

    new-instance v0, LG/g;

    const/4 v1, 0x0

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, LG/g;-><init>(II)V

    sput-object v0, LG/g;->m:LG/g;

    new-instance v0, LG/g;

    const/4 v1, 0x0

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, LG/g;-><init>(II)V

    sput-object v0, LG/g;->n:LG/g;

    new-instance v0, LG/g;

    const/4 v1, 0x0

    const/16 v2, 0x9

    invoke-direct {v0, v1, v2}, LG/g;-><init>(II)V

    sput-object v0, LG/g;->o:LG/g;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, LG/g;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    iget v1, v0, LG/g;->e:I

    packed-switch v1, :pswitch_data_0

    new-instance v1, LG/N;

    invoke-direct {v1}, LG/N;-><init>()V

    return-object v1

    :pswitch_0
    sget-object v1, LI/l;->a:LD0/J;

    return-object v1

    :pswitch_1
    const/4 v1, 0x0

    int-to-float v1, v1

    new-instance v2, LP0/e;

    invoke-direct {v2, v1}, LP0/e;-><init>(F)V

    return-object v2

    :pswitch_2
    new-instance v1, LG/E;

    invoke-direct {v1}, LG/E;-><init>()V

    return-object v1

    :pswitch_3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :pswitch_4
    new-instance v1, LG/z;

    invoke-direct {v1}, LG/z;-><init>()V

    return-object v1

    :pswitch_5
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :pswitch_6
    sget-wide v1, Lc0/u;->b:J

    new-instance v3, Lc0/u;

    invoke-direct {v3, v1, v2}, Lc0/u;-><init>(J)V

    return-object v3

    :pswitch_7
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v1

    :pswitch_8
    const-wide/16 v16, 0x0

    const-wide/16 v18, 0x0

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const-wide/16 v8, 0x0

    const-wide/16 v10, 0x0

    const-wide/16 v12, 0x0

    const-wide/16 v14, 0x0

    const/16 v20, -0x1

    invoke-static/range {v2 .. v20}, LG/h;->b(JJJJJJJJJI)LG/f;

    move-result-object v1

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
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
