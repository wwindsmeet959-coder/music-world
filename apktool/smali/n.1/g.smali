.class public final Ln/g;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final f:Ln/g;

.field public static final g:Ln/g;

.field public static final h:Ln/g;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Ln/g;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ln/g;-><init>(II)V

    sput-object v0, Ln/g;->f:Ln/g;

    new-instance v0, Ln/g;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Ln/g;-><init>(II)V

    sput-object v0, Ln/g;->g:Ln/g;

    new-instance v0, Ln/g;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Ln/g;-><init>(II)V

    sput-object v0, Ln/g;->h:Ln/g;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Ln/g;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Ln/g;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lo/c0;

    sget-object p1, Ln/q;->b:Lo/S;

    return-object p1

    :pswitch_0
    check-cast p1, Lc0/u;

    iget-wide v0, p1, Lc0/u;->a:J

    sget-object p1, Ld0/d;->t:Ld0/l;

    invoke-static {v0, v1, p1}, Lc0/u;->b(JLd0/c;)J

    move-result-wide v0

    invoke-static {v0, v1}, Lc0/u;->i(J)F

    move-result p1

    invoke-static {v0, v1}, Lc0/u;->h(J)F

    move-result v2

    invoke-static {v0, v1}, Lc0/u;->f(J)F

    move-result v3

    invoke-static {v0, v1}, Lc0/u;->e(J)F

    move-result v0

    new-instance v1, Lo/q;

    invoke-direct {v1, v0, p1, v2, v3}, Lo/q;-><init>(FFFF)V

    return-object v1

    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
