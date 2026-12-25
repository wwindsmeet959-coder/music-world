.class public final synthetic LN2/k;
.super LE2/j;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final l:LN2/k;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v6, LN2/k;

    const-string v4, "next()Lkotlin/text/MatchResult;"

    const/4 v5, 0x0

    const/4 v1, 0x1

    const-class v2, LN2/i;

    const-string v3, "next"

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, LE2/j;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v6, LN2/k;->l:LN2/k;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LN2/i;

    const-string v0, "p0"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, LN2/i;->c()LN2/i;

    move-result-object p1

    return-object p1
.end method
