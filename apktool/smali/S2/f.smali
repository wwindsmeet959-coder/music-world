.class public final synthetic LS2/f;
.super LE2/j;
.source "SourceFile"

# interfaces
.implements LD2/e;


# static fields
.field public static final l:LS2/f;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v6, LS2/f;

    const-string v4, "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;"

    const/4 v5, 0x1

    const/4 v1, 0x2

    const-class v2, LS2/g;

    const-string v3, "createSegment"

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, LE2/j;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v6, LS2/f;->l:LS2/f;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    move-object v3, p2

    check-cast v3, LS2/m;

    sget-object p1, LS2/g;->a:LS2/m;

    new-instance p1, LS2/m;

    iget-object v4, v3, LS2/m;->e:LS2/e;

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    const/4 v5, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v5}, LS2/m;-><init>(JLS2/m;LS2/e;I)V

    return-object p1
.end method
