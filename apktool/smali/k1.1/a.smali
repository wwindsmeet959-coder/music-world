.class public final Lk1/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final e:Lk1/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lk1/a;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, Lk1/a;->e:Lk1/a;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Landroid/content/Context;

    const-string v0, "it"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object p1, Lr2/t;->d:Lr2/t;

    return-object p1
.end method
