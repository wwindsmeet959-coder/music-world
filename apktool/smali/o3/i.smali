.class public abstract Lo3/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo3/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lo3/h;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lo3/i;->a:Lo3/h;

    return-void
.end method


# virtual methods
.method public a(Lo3/o;Lo3/A;)V
    .locals 1

    const-string v0, "connection"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "settings"

    invoke-static {p1, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public abstract b(Lo3/w;)V
.end method
